package com.ked.licenseLIC;

import com.neopsis.envas.commons.license.NvLicenseManager;

import javax.baja.sys.*;
import javax.baja.license.*;

public class BFirstComponent extends BComponent {

    public static final Property timeExecuted = newProperty(Flags.SUMMARY, BAbsTime.DEFAULT, null);
    public static final Property alarmType = newProperty(Flags.SUMMARY, "Heating Coil", null);
    public static final Action execute = newAction(Flags.SUMMARY, null);

    public BAbsTime getTimeExecuted() { return (BAbsTime) get(timeExecuted); }
    public void setTimeExecuted(BAbsTime v) { set(timeExecuted, v, null); }

    public String getAlarmType() { return getString(alarmType); }
    public void setAlarmType(String v) { setString(alarmType, v, null); }

    public void execute() { invoke(execute, null, null); }

    public void doExecute() {
        try {
            // ✅ Check license feature at runtime
            NvLicenseManager licenseManager = (NvLicenseManager) Sys.getLicenseManager();
            licenseManager.checkFeature("KED", "DemoFeature");

            System.out.println("✅ License valid! Alarm Type: " + getAlarmType() + " at " + BAbsTime.now());
            setTimeExecuted(BAbsTime.now());
        }
        catch (FeatureNotLicensedException e) {
            System.out.println("Feature not licensed: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("License validation failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Type getType() { return TYPE; }
    public static final Type TYPE = Sys.loadType(BFirstComponent.class);
}
