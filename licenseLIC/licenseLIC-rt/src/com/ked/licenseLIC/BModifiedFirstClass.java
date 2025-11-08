package com.ked.licenseLIC;

import com.neopsis.envas.commons.license.NvLicenseLocalManager;
import com.neopsis.envas.commons.license.NvLicenseManager;
import javax.baja.nre.annotations.*;
import javax.baja.sys.*;
import javax.baja.timezone.BTimeZone;
import javax.baja.license.FeatureNotLicensedException;

@NiagaraType

@NiagaraProperty(
        name = "timeExecuted",
        type = "BAbsTime",
        defaultValue = "BAbsTime.DEFAULT",
        flags = Flags.READONLY | Flags.SUMMARY,
        facets = {
                @Facet(name = "BFacets.SHOW_SECONDS", value = "BBoolean.TRUE"),
                @Facet(name = "BFacets.TIME_ZONE", value = "BTimeZone.UTC")
        }
)

@NiagaraProperty(
        name = "alarmType",
        type = "String",
        defaultValue = "",
        flags = Flags.SUMMARY,
        facets = {
                @Facet(name = "BFacets.FIELD_EDITOR", value = "\"alarm:AlarmClassFE\""),
                @Facet(name = "BFacets.UX_FIELD_EDITOR", value = "\"alarm:AlarmClassEditor\"")
        }
)

@NiagaraAction(
        name = "execute",
        flags = Flags.SUMMARY
)

@NiagaraTopic(
        name = "statusTopic",
        eventType = "BDouble"
)
public class BModifiedFirstClass extends BComponent {
//region /*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
//@formatter:off
    /*@ $com.ked.licenseLIC.BModifiedFirstClass(4055905357)1.0$ @*/

    //region Property "timeExecuted"
    public static final Property timeExecuted = newProperty(
            Flags.READONLY | Flags.SUMMARY,
            BAbsTime.DEFAULT,
            BFacets.make(
                    BFacets.make(BFacets.SHOW_SECONDS, BBoolean.TRUE),
                    BFacets.make(BFacets.TIME_ZONE, BTimeZone.UTC)
            )
    );
    public BAbsTime getTimeExecuted() { return (BAbsTime)get(timeExecuted); }
    public void setTimeExecuted(BAbsTime v) { set(timeExecuted, v, null); }
//endregion

    //region Property "alarmType"
    public static final Property alarmType = newProperty(
            Flags.SUMMARY,
            "",
            BFacets.make(
                    BFacets.make(BFacets.FIELD_EDITOR, "alarm:AlarmClassFE"),
                    BFacets.make(BFacets.UX_FIELD_EDITOR, "alarm:AlarmClassEditor")
            )
    );
    public String getAlarmType() { return getString(alarmType); }
    public void setAlarmType(String v) { setString(alarmType, v, null); }
//endregion

    //region Action "execute"
    public static final Action execute = newAction(Flags.SUMMARY, null);
    public void execute() { invoke(execute, null, null); }
//endregion

    //region Topic "statusTopic"
    public static final Topic statusTopic = newTopic(0, null);
    public void fireStatusTopic(BDouble event) { fire(statusTopic, event, null); }
//endregion

    //region Type
    @Override
    public Type getType() { return TYPE; }
    public static final Type TYPE = Sys.loadType(BModifiedFirstClass.class);
//endregion
//@formatter:on
//endregion

    // REPLACE THIS WITH ACTUAL PUBLIC KEY FROM CreateLicenseFile OUTPUT
    private static final String PUBLIC_KEY = "308201B83082012C06072A8648CE3804013082011F02818100FD7F53811D75122952DF4A9C2EECE4E7F611B7523CEF4400C31E3F80B6512669455D402251FB593D8D58FABFC5F5BA30F6CB9B556CD7813B801D346FF26660B76B9950A5A49F9FE8047B1022C24FBBA9D7FEB7C61BF83B57E7C6A8A6150F04FB83F6D3C51EC3023554135A169132F675F3AE2B61D72AEFF22203199DD14801C70215009760508F15230BCCB292B982A2EB840BF0581CF502818100F7E1A085D69B3DDECBBCAB5C36B857B97994AFBBFA3AEA82F9574C0B3D0782675159578EBAD4594FE67107108180B449167123E84C281613B7CF09328CC8A6E13C167A8B547C8D28E0A3AE1E2BB3A675916EA37F0BFA213562F1FB627A01243BCCA4F1BEA8519089A883DFE15AE59F06928B665E807B552564014C3BFECF492A0381850002818100C23F18DD78627B7E9B8E26BDC88B6E91140E79D1BD0CA729591804341AF0D00BAE2E4C33DEB66FA075D778BA55A93BDF67D47689F4532325D240C14C32EAD16F096D1C038D3DAF5D01377B07F6003AEA70A5FFEAA14DF386FD53E14DA5FDE560174B858A835675C43E37EF2613BE635F521542A2108E8B862D40429AF03238CF";

    public void doExecute() {
        try {

            String niagaraHome = Sys.getNiagaraUserHome().toString();
            System.out.println("niagaraHome" + niagaraHome);
            // Use built-in NvLicenseLocalManager directly - NO CUSTOM MyLicenseManager
            NvLicenseManager licenseManager = NvLicenseLocalManager.make(PUBLIC_KEY);

            // Check if feature is licensed
            licenseManager.checkFeature("KED", "DemoFeature");

            System.out.println(" License valid! Executing action...");
            System.out.println("Alarm Type: " + getAlarmType());

            // Your business logic
            BAbsTime now = BAbsTime.now();
            setTimeExecuted(now);
            fireStatusTopic(BDouble.make(now.getMillis()));

        } catch (FeatureNotLicensedException e) {
            System.out.println(" Feature not licensed: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("License validation failed: " + e.getMessage());
        }
    }
}