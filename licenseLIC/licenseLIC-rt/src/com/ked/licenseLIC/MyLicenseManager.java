package com.ked.licenseLIC;

import com.neopsis.envas.commons.license.NvLicense;
import com.neopsis.envas.commons.license.NvLicenseManager;
import com.neopsis.envas.commons.license.util.LicenseUtils;

import javax.baja.license.Feature;
import javax.baja.license.FeatureNotLicensedException;
import java.io.File;
import java.util.ArrayList;

public class MyLicenseManager extends NvLicenseManager {
    private String licenseFilePath;

    public MyLicenseManager(String licenseFilePath) {
        this.licenseFilePath = licenseFilePath;
    }

    @Override
    protected NvLicense[] loadLicenses() {
        ArrayList<NvLicense> licenses = new ArrayList<>();

        try {
            File licenseFile = new File(licenseFilePath);
            if (licenseFile.exists()) {
                // Use the correct LicenseUtils that works with NvAbstractLicense
                NvLicense license = LicenseUtils.readLicense(licenseFilePath, NvLicense.class);
                licenses.add(license);
                System.out.println(" License loaded from: " + licenseFilePath);
            } else {
                System.out.println(" License file not found: " + licenseFilePath);
            }
        } catch (Exception e) {
            System.err.println(" Error loading license: " + e.getMessage());
            e.printStackTrace();
        }

        return licenses.toArray(new NvLicense[0]);
    }

    @Override
    protected void reload() {
        load();
    }

    // Helper method to check if feature exists and is valid
    public boolean isFeatureLicensed(String vendor, String feature) {
        try {
            Feature f = getFeature(vendor, feature);
            f.check(); // Check expiration
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}