package com.tencent.liteav;

import android.graphics.Bitmap;
import com.tencent.liteav.audio.b;
import com.tencent.smtt.sdk.TbsListener;

/* compiled from: TXCLivePushConfig.java */
/* loaded from: classes3.dex */
public class h implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public int f1192a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f1193b = 0;
    public int c = 400;
    public int d = 600;
    public int e = 300;
    public int f = 5;
    public boolean g = true;
    public int h = 20;
    public int i = 1;
    public int j = 2;
    public int k = 1;
    public int l = 1;
    public boolean m = true;
    public boolean n = true;
    public int o = 3;
    public int p = 3;
    public int q = b.f704a;
    public int r = b.f705b;
    public boolean s = true;
    public Bitmap t = null;
    public int u = 300;
    public int v = 10;
    public int w = 1;
    public Bitmap x = null;
    public int y = 0;
    public int z = 0;
    public float A = 0.0f;
    public float B = 0.0f;
    public float C = -1.0f;
    public boolean D = true;
    public boolean E = false;
    public boolean F = false;
    public boolean G = true;
    public int H = 1;
    public boolean I = false;
    public boolean J = false;
    public int K = 0;
    public boolean L = false;
    public boolean M = true;
    public boolean N = false;

    public boolean a() {
        switch (this.k) {
            case 0:
                this.f1192a = 368;
                this.f1193b = 640;
                break;
            case 1:
                this.f1192a = 544;
                this.f1193b = 960;
                break;
            case 2:
                this.f1192a = 720;
                this.f1193b = 1280;
                break;
            case 3:
                this.f1192a = 640;
                this.f1193b = 368;
                return true;
            case 4:
                this.f1192a = 960;
                this.f1193b = 544;
                return true;
            case 5:
                this.f1192a = 1280;
                this.f1193b = 720;
                return true;
            case 6:
                this.f1192a = 320;
                this.f1193b = 480;
                break;
            case 7:
                this.f1192a = 192;
                this.f1193b = 320;
                break;
            case 8:
                this.f1192a = 272;
                this.f1193b = 480;
                break;
            case 9:
                this.f1192a = 320;
                this.f1193b = 192;
                return true;
            case 10:
                this.f1192a = 480;
                this.f1193b = 272;
                return true;
            case 11:
                this.f1192a = TbsListener.ErrorCode.TPATCH_VERSION_FAILED;
                this.f1193b = 320;
                break;
            case 12:
                this.f1192a = 368;
                this.f1193b = 480;
                break;
            case 13:
                this.f1192a = 480;
                this.f1193b = 640;
                break;
            case 14:
                this.f1192a = 320;
                this.f1193b = TbsListener.ErrorCode.TPATCH_VERSION_FAILED;
                return true;
            case 15:
                this.f1192a = 480;
                this.f1193b = 368;
                return true;
            case 16:
                this.f1192a = 640;
                this.f1193b = 480;
                return true;
            case 17:
                this.f1192a = 480;
                this.f1193b = 480;
                break;
            case 18:
                this.f1192a = 272;
                this.f1193b = 272;
                break;
            case 19:
                this.f1192a = TbsListener.ErrorCode.STARTDOWNLOAD_1;
                this.f1193b = TbsListener.ErrorCode.STARTDOWNLOAD_1;
                break;
            default:
                this.f1192a = 368;
                this.f1193b = 640;
                break;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object clone() throws CloneNotSupportedException {
        return (h) super.clone();
    }
}
