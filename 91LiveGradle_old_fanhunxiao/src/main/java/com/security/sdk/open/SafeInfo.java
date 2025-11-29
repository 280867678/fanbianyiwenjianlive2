package com.security.sdk.open;

import android.content.Context;
import com.google.gson.GsonBuilder;
import com.security.sdk.C2742b;
import com.security.sdk.C2746c;

public class SafeInfo {
    private String ANDROID_ID;
    private String BASE_INFO;
    private String BOARD;
    private String BOOTLOADER;
    private String BRAND;
    private String BluetoothMAC;
    private String CPU_ABI;
    private String CPU_ABI2;
    private String DEVICE;
    private String DEVICE_NUMBER;
    private String DISPLAY;
    private String FINGERPRINT;
    private String HARDWARE;
    private String HOST;

    /* renamed from: ID */
    private String f1857ID;
    private String IMEI;
    private String IMSI;
    private String MANUFACTURER;
    private String MODEL;
    private String PRODUCT;
    private String RadioVersion;
    private String SERIAL;
    private long SystemTime;
    private String SystemVersion;
    private String TAGS;
    private String TIME;
    private String TYPE;
    private String USER;
    private String WifiMAC;

    public String getSafeInfo(Context context) {
        this.SystemTime = System.currentTimeMillis();
        this.BOARD = C2742b.m2105a();
        this.BOOTLOADER = C2742b.m2106b();
        this.BRAND = C2742b.m2107c();
        this.CPU_ABI = C2742b.m2108d();
        this.CPU_ABI2 = C2742b.m2109e();
        this.DEVICE = C2742b.m2110f();
        this.DISPLAY = C2742b.m2111g();
        this.RadioVersion = C2742b.m2112h();
        this.FINGERPRINT = C2742b.m2113i();
        this.HARDWARE = C2742b.m2114j();
        this.HOST = C2742b.m2115k();
        this.f1857ID = C2742b.m2116l();
        this.MANUFACTURER = C2742b.m2117m();
        this.MODEL = C2742b.m2118n();
        this.SERIAL = C2742b.m2119o();
        this.PRODUCT = C2742b.m2120p();
        this.TAGS = C2742b.m2121q();
        this.TIME = C2742b.m2122r();
        this.TYPE = C2742b.m2123s();
        this.USER = C2742b.m2124t();
        this.SystemVersion = C2742b.m2125u();
        this.DEVICE_NUMBER = C2746c.m2131a(context);
        this.IMEI = C2746c.m2133b(context);
        this.IMSI = C2746c.m2134c(context);
        this.WifiMAC = C2746c.m2130a();
        this.ANDROID_ID = C2746c.m2135d(context);
        this.BluetoothMAC = C2746c.m2132b();
        this.BASE_INFO = C2746c.m2136e(context);
        return new GsonBuilder().disableHtmlEscaping().create().toJson(this);
    }
}
