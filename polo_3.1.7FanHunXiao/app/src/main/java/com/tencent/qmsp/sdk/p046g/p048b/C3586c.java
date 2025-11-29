package com.tencent.qmsp.sdk.p046g.p048b;

import android.content.Context;
import android.text.TextUtils;
import com.flurry.android.Constants;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.qmsp.sdk.base.AbstractC3502b;
import com.tencent.qmsp.sdk.base.C3507f;
import com.tencent.qmsp.sdk.base.IVendorCallback;
import com.tencent.qmsp.sdk.p046g.p048b.C3583a;
import java.security.MessageDigest;

/* renamed from: com.tencent.qmsp.sdk.g.b.c */
/* loaded from: classes2.dex */
public class C3586c implements AbstractC3502b {

    /* renamed from: a */
    public Context f10656a;

    /* renamed from: b */
    public IVendorCallback f10657b;

    /* renamed from: c */
    public String f10658c = null;

    /* renamed from: d */
    public boolean f10659d = false;

    /* renamed from: com.tencent.qmsp.sdk.g.b.c$a */
    /* loaded from: classes2.dex */
    public class RunnableC3587a implements Runnable {
        public RunnableC3587a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3583a.C3584a a = C3583a.m12096a(C3586c.this.f10656a);
                C3586c.this.f10658c = a.m12095a();
                a.m12094b();
                if (!TextUtils.isEmpty(C3586c.this.f10658c)) {
                    C3586c.this.f10659d = true;
                }
                if (C3586c.this.f10657b != null) {
                    C3586c.this.f10657b.onResult(C3586c.this.f10659d, C3586c.this.m12090a(C3507f.m12327a(C3586c.this.f10656a)), C3586c.this.f10658c);
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (TextUtils.isEmpty(C3586c.this.f10658c)) {
                    C3586c.this.f10659d = false;
                }
                if (C3586c.this.f10657b != null) {
                    IVendorCallback iVendorCallback = C3586c.this.f10657b;
                    boolean z = C3586c.this.f10659d;
                    C3586c cVar = C3586c.this;
                    iVendorCallback.onResult(z, cVar.m12090a(C3507f.m12327a(cVar.f10656a)), C3586c.this.f10658c);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m12090a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append("0x1008611");
            sb.append(str);
            sb.append("0xdzfdweiwu");
            return m12087b(sb.toString());
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    private String m12087b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String str2 = "";
            for (byte b : MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes())) {
                String hexString = Integer.toHexString(b & Constants.UNKNOWN);
                if (hexString.length() == 1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("0");
                    sb.append(hexString);
                    hexString = sb.toString();
                }
                str2 = str2 + hexString;
            }
            return str2;
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public String mo12009a() {
        return this.f10658c;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: a */
    public void mo12008a(Context context, IVendorCallback iVendorCallback) {
        this.f10656a = context;
        this.f10657b = iVendorCallback;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: b */
    public String mo12006b() {
        return m12090a(C3507f.m12327a(this.f10656a));
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: c */
    public void mo12005c() {
        new Thread(new RunnableC3587a()).start();
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: d */
    public boolean mo12004d() {
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: e */
    public boolean mo12003e() {
        return false;
    }

    @Override // com.tencent.qmsp.sdk.base.AbstractC3502b
    /* renamed from: f */
    public void mo12002f() {
    }
}
