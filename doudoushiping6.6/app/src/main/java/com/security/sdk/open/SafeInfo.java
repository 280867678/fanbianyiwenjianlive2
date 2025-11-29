package com.security.sdk.open;

import android.content.Context;
import com.google.gson.GsonBuilder;
import com.security.sdk.C11564b;
import com.security.sdk.C11568c;

/* loaded from: classes3.dex */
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
    private String f39712ID;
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
        this.BOARD = C11564b.m33215a();
        this.BOOTLOADER = C11564b.m33214b();
        this.BRAND = C11564b.m33213c();
        this.CPU_ABI = C11564b.m33212d();
        this.CPU_ABI2 = C11564b.m33211e();
        this.DEVICE = C11564b.m33210f();
        this.DISPLAY = C11564b.m33209g();
        this.RadioVersion = C11564b.m33208h();
        this.FINGERPRINT = C11564b.m33207i();
        this.HARDWARE = C11564b.m33206j();
        this.HOST = C11564b.m33205k();
        this.f39712ID = C11564b.m33204l();
        this.MANUFACTURER = C11564b.m33203m();
        this.MODEL = C11564b.m33202n();
        this.SERIAL = C11564b.m33201o();
        this.PRODUCT = C11564b.m33200p();
        this.TAGS = C11564b.m33199q();
        this.TIME = C11564b.m33198r();
        this.TYPE = C11564b.m33197s();
        this.USER = C11564b.m33196t();
        this.SystemVersion = C11564b.m33195u();
        this.DEVICE_NUMBER = C11568c.m33190a(context);
        this.IMEI = C11568c.m33188b(context);
        this.IMSI = C11568c.m33187c(context);
        this.WifiMAC = C11568c.m33191a();
        this.ANDROID_ID = C11568c.m33186d(context);
        this.BluetoothMAC = C11568c.m33189b();
        this.BASE_INFO = C11568c.m33185e(context);
        return new GsonBuilder().disableHtmlEscaping().create().toJson(this);
    }
}
