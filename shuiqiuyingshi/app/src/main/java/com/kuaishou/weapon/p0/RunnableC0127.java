package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʽʿ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC0127 implements Runnable {

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f182;

    /* renamed from: com.kuaishou.weapon.p0.ʽʿ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class C0128 implements AbstractC0124 {
        public C0128() {
        }

        @Override // com.kuaishou.weapon.p0.AbstractC0124
        /* renamed from: ʻ */
        public void mo1553(String str) {
        }

        @Override // com.kuaishou.weapon.p0.AbstractC0124
        /* renamed from: ʼ */
        public void mo1554(String str) {
            try {
                RunnableC0127.this.m1679(str);
            } catch (Exception unused) {
            }
        }
    }

    public RunnableC0127(Context context) {
        this.f182 = context;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:59:0x00f0
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:82)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:48)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:40)
        */
    /* renamed from: ʼ  reason: contains not printable characters */
    private com.kuaishou.weapon.p0.C0183 m1678(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 1142
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.RunnableC0127.m1678(java.lang.String):com.kuaishou.weapon.p0.ˏ");
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String str = C0116.f138 + C0116.f141;
            String m1677 = C0126.m1677(this.f182);
            if (!TextUtils.isEmpty(m1677)) {
                str = str + "?" + m1677;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject m1675 = C0126.m1675(this.f182);
            if (m1675 != null) {
                jSONObject.put("data", new C0068(this.f182).m1464(m1675.toString()));
            }
            C0117.m1616().mo1626(new C0119(str, jSONObject), new C0128());
        } catch (Exception unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1679(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("result", 0) != 1) {
                return;
            }
            String m1462 = new C0068(this.f182).m1462(jSONObject.getString("antispamPluginRsp"));
            if (TextUtils.isEmpty(m1462)) {
                return;
            }
            C0183 m1678 = m1678(m1462);
            C0145 m1703 = C0145.m1703(this.f182);
            if (m1678 != null) {
                m1703.m1714(str, m1678);
            } else {
                m1703.m1711(System.currentTimeMillis());
            }
        } catch (Exception unused) {
        }
    }
}
