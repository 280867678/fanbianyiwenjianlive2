package com.ss.android.downloadlib.addownload.b;

import org.json.JSONObject;

/* compiled from: DownloadInstallInfo.java */
/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static int f4195a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static int f4196b = 1;
    public static int c = 2;
    private int d = f4195a;
    private long e = 0;
    private JSONObject f = null;
    private int g = 0;
    private String h = "";
    private String i = "";

    public boolean a() {
        return this.d == f4196b;
    }

    public int b() {
        return this.g;
    }

    public c a(int i) {
        this.d = i;
        return this;
    }

    public c b(int i) {
        this.g = i;
        return this;
    }
}
