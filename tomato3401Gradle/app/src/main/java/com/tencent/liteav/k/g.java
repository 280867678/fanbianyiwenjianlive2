package com.tencent.liteav.k;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.b.ai;
import com.tencent.liteav.beauty.b.s;
import com.tencent.liteav.k.n;
import java.io.IOException;

/* compiled from: TXCGPULightingFilter.java */
/* loaded from: classes3.dex */
public class g {
    private Context c;

    /* renamed from: a  reason: collision with root package name */
    private ai f1237a = null;

    /* renamed from: b  reason: collision with root package name */
    private s f1238b = null;
    private String d = "Lighting";
    private n.h e = null;

    public g(Context context) {
        this.c = null;
        this.c = context;
    }

    public boolean a(int i, int i2) {
        return c(i, i2);
    }

    private boolean c(int i, int i2) {
        Context context = this.c;
        if (context == null) {
            TXCLog.e(this.d, "mContext is null!");
            return false;
        }
        AssetManager assets = context.getResources().getAssets();
        Bitmap bitmap = null;
        try {
            bitmap = BitmapFactory.decodeStream(assets.open("fennen.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (this.f1237a == null) {
            this.f1237a = new ai(bitmap);
            this.f1237a.a(true);
            if (!this.f1237a.c()) {
                TXCLog.e(this.d, "mLoopupInvertFilter init error!");
                return false;
            }
        }
        this.f1237a.a(i, i2);
        try {
            bitmap = BitmapFactory.decodeStream(assets.open("qingliang.png"));
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        if (this.f1238b == null) {
            this.f1238b = new s(bitmap);
            this.f1238b.a(true);
            if (!this.f1238b.c()) {
                TXCLog.e(this.d, "mLoopupFilter init error!");
                return false;
            }
        }
        this.f1238b.a(i, i2);
        return true;
    }

    public void a() {
        ai aiVar = this.f1237a;
        if (aiVar != null) {
            aiVar.e();
            this.f1237a = null;
        }
        s sVar = this.f1238b;
        if (sVar != null) {
            sVar.e();
            this.f1238b = null;
        }
    }

    public void b(int i, int i2) {
        c(i, i2);
    }

    public void a(n.h hVar) {
        this.e = hVar;
        n.h hVar2 = this.e;
        if (hVar2 != null) {
            ai aiVar = this.f1237a;
            if (aiVar != null) {
                aiVar.a(hVar2.f1259a / 5.0f);
                this.f1237a.b(this.e.f1259a * 1.5f);
            }
            s sVar = this.f1238b;
            if (sVar != null) {
                sVar.a(this.e.f1259a / 5.0f);
            }
        }
    }

    public int a(int i) {
        n.h hVar = this.e;
        if (hVar == null || hVar.f1259a <= 0.0f) {
            return i;
        }
        ai aiVar = this.f1237a;
        if (aiVar != null) {
            i = aiVar.a(i);
        }
        s sVar = this.f1238b;
        return sVar != null ? sVar.a(i) : i;
    }

    public void b() {
        a();
    }
}
