package com.tencent.liteav.p380k;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.p369b.C12503ai;
import com.tencent.liteav.beauty.p369b.C12531s;
import com.tencent.liteav.p380k.C12802n;
import java.io.IOException;

/* renamed from: com.tencent.liteav.k.g */
/* loaded from: classes4.dex */
public class C12793g {

    /* renamed from: c */
    private Context f44507c;

    /* renamed from: a */
    private C12503ai f44505a = null;

    /* renamed from: b */
    private C12531s f44506b = null;

    /* renamed from: d */
    private String f44508d = "Lighting";

    /* renamed from: e */
    private C12802n.C12812h f44509e = null;

    public C12793g(Context context) {
        this.f44507c = null;
        this.f44507c = context;
    }

    /* renamed from: a */
    public boolean m28341a(int i, int i2) {
        return m28337c(i, i2);
    }

    /* renamed from: c */
    private boolean m28337c(int i, int i2) {
        Context context = this.f44507c;
        if (context == null) {
            TXCLog.m29916e(this.f44508d, "mContext is null!");
            return false;
        }
        AssetManager assets = context.getResources().getAssets();
        Bitmap bitmap = null;
        try {
            bitmap = BitmapFactory.decodeStream(assets.open("fennen.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (this.f44505a == null) {
            this.f44505a = new C12503ai(bitmap);
            this.f44505a.mo28355a(true);
            if (!this.f44505a.mo29655c()) {
                TXCLog.m29916e(this.f44508d, "mLoopupInvertFilter init error!");
                return false;
            }
        }
        this.f44505a.mo28335a(i, i2);
        try {
            bitmap = BitmapFactory.decodeStream(assets.open("qingliang.png"));
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        if (this.f44506b == null) {
            this.f44506b = new C12531s(bitmap);
            this.f44506b.mo28355a(true);
            if (!this.f44506b.mo29655c()) {
                TXCLog.m29916e(this.f44508d, "mLoopupFilter init error!");
                return false;
            }
        }
        this.f44506b.mo28335a(i, i2);
        return true;
    }

    /* renamed from: a */
    public void m28343a() {
        C12503ai aiVar = this.f44505a;
        if (aiVar != null) {
            aiVar.mo28353e();
            this.f44505a = null;
        }
        C12531s sVar = this.f44506b;
        if (sVar != null) {
            sVar.mo28353e();
            this.f44506b = null;
        }
    }

    /* renamed from: b */
    public void m28338b(int i, int i2) {
        m28337c(i, i2);
    }

    /* renamed from: a */
    public void m28340a(C12802n.C12812h hVar) {
        this.f44509e = hVar;
        C12802n.C12812h hVar2 = this.f44509e;
        if (hVar2 != null) {
            C12503ai aiVar = this.f44505a;
            if (aiVar != null) {
                aiVar.m29661a(hVar2.f44598a / 5.0f);
                this.f44505a.m29726b(this.f44509e.f44598a * 1.5f);
            }
            C12531s sVar = this.f44506b;
            if (sVar != null) {
                sVar.m29661a(this.f44509e.f44598a / 5.0f);
            }
        }
    }

    /* renamed from: a */
    public int m28342a(int i) {
        C12802n.C12812h hVar = this.f44509e;
        if (hVar == null || hVar.f44598a <= 0.0f) {
            return i;
        }
        C12503ai aiVar = this.f44505a;
        if (aiVar != null) {
            i = aiVar.mo29296a(i);
        }
        C12531s sVar = this.f44506b;
        return sVar != null ? sVar.mo29296a(i) : i;
    }

    /* renamed from: b */
    public void m28339b() {
        m28343a();
    }
}
