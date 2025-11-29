package tencent.p056b5;

import android.media.MediaDrm;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tencent.p056b5.DefaultDrmSessionManager;
import tencent.p056b5.ExoMediaDrm;
import tencent.p679v4.C;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;

/* renamed from: tencent.b5.e0 */
/* loaded from: classes.dex */
public final class FrameworkMediaDrm implements ExoMediaDrm {

    /* renamed from: d */
    public static final /* synthetic */ int f5752d = 0;

    /* renamed from: a */
    public final UUID f5753a;

    /* renamed from: b */
    public final MediaDrm f5754b;

    /* renamed from: c */
    public int f5755c;

    public FrameworkMediaDrm(UUID uuid) {
        UUID uuid2;
        Objects.requireNonNull(uuid);
        C5817h0.m2457g(!C.f21913b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f5753a = uuid;
        MediaDrm mediaDrm = new MediaDrm((C6958m0.f26345a >= 27 || !C.f21914c.equals(uuid)) ? uuid : uuid2);
        this.f5754b = mediaDrm;
        this.f5755c = 1;
        if (C.f21915d.equals(uuid) && "ASUS_Z00AD".equals(C6958m0.f26348d)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: a */
    public Class<FrameworkMediaCrypto> mo9747a() {
        return FrameworkMediaCrypto.class;
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: b */
    public void mo9746b(byte[] bArr, byte[] bArr2) {
        this.f5754b.restoreKeys(bArr, bArr2);
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: c */
    public Map<String, String> mo9745c(byte[] bArr) {
        return this.f5754b.queryKeyStatus(bArr);
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: d */
    public void mo9744d(byte[] bArr) {
        this.f5754b.closeSession(bArr);
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: e */
    public void mo9743e(final ExoMediaDrm.AbstractC0996b bVar) {
        this.f5754b.setOnEventListener(new MediaDrm.OnEventListener() { // from class: tencent.b5.o
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                FrameworkMediaDrm e0Var = FrameworkMediaDrm.this;
                ExoMediaDrm.AbstractC0996b bVar2 = bVar;
                Objects.requireNonNull(e0Var);
                DefaultDrmSessionManager.HandlerC1021c cVar = ((DefaultDrmSessionManager.C1020b) bVar2).this$0.f5832x;
                Objects.requireNonNull(cVar);
                cVar.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: f */
    public byte[] mo9742f(byte[] bArr, byte[] bArr2) {
        if (C.f21914c.equals(this.f5753a) && C6958m0.f26345a < 27) {
            try {
                JSONObject jSONObject = new JSONObject(C6958m0.m614o(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (i != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    sb.append("{\"k\":\"");
                    sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kid\":\"");
                    sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = C6958m0.m649D(sb.toString());
            } catch (JSONException e) {
                String o = C6958m0.m614o(bArr2);
                Log.m585b("ClearKeyUtil", o.length() != 0 ? "Failed to adjust response data: ".concat(o) : new String("Failed to adjust response data: "), e);
            }
        }
        return this.f5754b.provideKeyResponse(bArr, bArr2);
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: g */
    public ExoMediaCrypto mo9741g(byte[] bArr) {
        int i = C6958m0.f26345a;
        boolean z = i < 21 && C.f21915d.equals(this.f5753a) && "L3".equals(this.f5754b.getPropertyString("securityLevel"));
        UUID uuid = this.f5753a;
        if (i < 27 && C.f21914c.equals(uuid)) {
            uuid = C.f21913b;
        }
        return new FrameworkMediaCrypto(uuid, bArr, z);
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: h */
    public ExoMediaDrm.C0998d mo9740h() {
        MediaDrm.ProvisionRequest provisionRequest = this.f5754b.getProvisionRequest();
        return new ExoMediaDrm.C0998d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: i */
    public void mo9739i(byte[] bArr) {
        this.f5754b.provideProvisionResponse(bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x01d3, code lost:
        if ("AFTT".equals(r5) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01d9, code lost:
        if (r1 != null) goto L83;
     */
    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p056b5.ExoMediaDrm.C0995a mo9738j(byte[] r17, java.util.List<tencent.p056b5.DrmInitData.C1027b> r18, int r19, java.util.HashMap<java.lang.String, java.lang.String> r20) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p056b5.FrameworkMediaDrm.mo9738j(byte[], java.util.List, int, java.util.HashMap):tencent.b5.c0$a");
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: k */
    public byte[] mo9737k() {
        return this.f5754b.openSession();
    }

    @Override // tencent.p056b5.ExoMediaDrm
    public synchronized void release() {
        int i = this.f5755c - 1;
        this.f5755c = i;
        if (i == 0) {
            this.f5754b.release();
        }
    }
}
