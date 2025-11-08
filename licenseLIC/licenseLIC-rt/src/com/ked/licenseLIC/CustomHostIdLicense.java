package com.ked.licenseLIC;


import com.alibaba.fastjson.annotation.JSONField;
import com.neopsis.license.HostIdLicense;


import java.util.Date;

public class CustomHostIdLicense extends HostIdLicense {

    @JSONField(name = "expirationDate")
    private Date expirationDate; // null = never expires

    public Date getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(Date expirationDate) {
        this.expirationDate = expirationDate;
    }

    public boolean isExpired() {
        if (expirationDate == null) return false; // never expires
        return expirationDate.before(new Date());
    }
}

