package com.ked.licenseLIC;

import com.neopsis.envas.commons.license.NvLicense;
import com.neopsis.envas.commons.license.NvLicenseFeature;
import com.neopsis.envas.commons.license.util.LicenseUtils;
import com.neopsis.envas.commons.license.util.ByteHex;

import javax.baja.sys.Sys;
import java.security.KeyPair;
import java.util.*;

public class CreateLicenseFile {

    public static void main(String[] args) {
        try {
            // Step 1: Generate Key Pair
            KeyPair keyPair = LicenseUtils.getKeyPair();
            String privateKey = ByteHex.convert(keyPair.getPrivate().getEncoded());
            String publicKey = ByteHex.convert(keyPair.getPublic().getEncoded());

            System.out.println("=== GENERATED KEYS ===");
            System.out.println("PRIVATE_KEY: " + privateKey);
            System.out.println("PUBLIC_KEY: " + publicKey);

            // Step 2: Create License - DEFINE HOST ID MANUALLY
            String hostId = "Win-DDA5-7041-22BE-E3C7"; // Change this to your actual host ID
            long oneYearFromNow = System.currentTimeMillis() + (365L * 24 * 60 * 60 * 1000);

            NvLicenseFeature feature = new NvLicenseFeature("KED", "DemoFeature", oneYearFromNow);
            feature.addOption("created", new Date().toString());

            List<NvLicenseFeature> features = new ArrayList<>();
            features.add(feature);

            NvLicense license = new NvLicense("KED", hostId, oneYearFromNow, "1.0", features);
            license.sign(privateKey);

            // Step 3: Save License File
            String licensePath = "C:/Niagara/Niagara-4.14.0.162/security/licenses/demo-license.l4e";
            LicenseUtils.writeLicense(license, licensePath);



            System.out.println("=== LICENSE CREATED ===");
            System.out.println("License saved to: " + licensePath);
            System.out.println("Host ID: " + hostId);
            System.out.println("Expires: " + new Date(oneYearFromNow));
            System.out.println("Use this PUBLIC_KEY in your component: " + publicKey);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}