package com.ked.licenseLIC;


import com.neopsis.license.ByteHex;
import com.neopsis.license.LicenseUtils;

import java.security.KeyPair;
import java.util.Calendar;
import java.util.Date;

public class LicenseCreator {
    public static void main(String[] args) throws Exception {
        //  Create a new custom license (with expiration support)
        CustomHostIdLicense license = new CustomHostIdLicense();
        license.setHostId("Win-DDA5-7041-22BE-E3C7");

        //  Set expiration date (custom or never)
        boolean neverExpire = false; // change to true for never-expiring license
        if (neverExpire) {
            license.setExpirationDate(null); // no expiry
        } else {
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.YEAR, 2); // valid for 2 years
            Date expiry = cal.getTime();
            license.setExpirationDate(expiry);
        }

        KeyPair keyPair = LicenseUtils.getKeyPair();

        String privateKey = ByteHex.convert(keyPair.getPrivate().getEncoded());
        String publicKey = ByteHex.convert(keyPair.getPublic().getEncoded());

        System.out.println(" Public key (keep safe for verification): " + publicKey);

        //  Sign license using private key
        LicenseUtils.sign(license, privateKey);

        //  Save license file
        String fileName = "C:\\myModules\\licenselic4.lic";
        LicenseUtils.writeLicense(license, fileName);

        //  Sign license with private key
        LicenseUtils.sign(license, privateKey);

        System.out.println(" License saved: " + fileName);
        System.out.println(" Public key (keep safe for verification): " + publicKey);
        System.out.println(" Expiration: " +
                (license.getExpirationDate() == null ? "Never" : license.getExpirationDate()));
    }
}
