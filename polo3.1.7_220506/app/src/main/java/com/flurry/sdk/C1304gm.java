package com.flurry.sdk;

import android.content.Intent;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import com.flurry.android.FlurryEventRecordStatus;
import com.flurry.sdk.C1093bt;
import com.flurry.sdk.C1306gn;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gm */
/* loaded from: classes.dex */
public final class C1304gm extends AbstractC1394jn {

    /* renamed from: a */
    public static final AtomicInteger f2970a = new AtomicInteger(0);

    public C1304gm(AbstractC1396jp jpVar) {
        super(jpVar);
    }

    /* renamed from: b */
    public static FlurryEventRecordStatus m19358b(Map<String, String> map, Map<String, String> map2, long j, long j2, List<String> list) {
        C1237fb.m19463a().m19462a(new C1304gm(new C1306gn("Flurry.purchase", f2970a.incrementAndGet(), C1306gn.EnumC1307a.PURCHASE_EVENT, map, map2, list, false, false, j, j2)));
        return FlurryEventRecordStatus.kFlurryEventRecorded;
    }

    /* renamed from: a */
    public static FlurryEventRecordStatus m19360a(@NonNull String str, Map<String, String> map, boolean z, boolean z2, long j, long j2) {
        HashMap hashMap;
        if (map.size() > 10) {
            hashMap = new HashMap();
            hashMap.put("fl.parameter.limit.exceeded", String.valueOf(map.size()));
            map.clear();
        } else {
            hashMap = null;
        }
        C1237fb.m19463a().m19462a(new C1304gm(new C1306gn(C1200dz.m19508a(str), f2970a.incrementAndGet(), C1306gn.EnumC1307a.CUSTOM_EVENT, map, hashMap, new ArrayList(), z, z2, j, j2)));
        return FlurryEventRecordStatus.kFlurryEventRecorded;
    }

    /* renamed from: a */
    public static void m19363a(int i, Intent intent, final Map<String, String> map, final long j, final long j2) {
        if (intent != null && intent.getExtras() != null) {
            Object obj = intent.getExtras().get("RESPONSE_CODE");
            int i2 = 0;
            if (obj == null) {
                C1150cy.m19601b("StreamingEventFrame", "Intent with no response code, assuming OK (known issue)");
            } else if (obj instanceof Integer) {
                i2 = ((Integer) obj).intValue();
            } else if (obj instanceof Long) {
                i2 = (int) ((Long) obj).longValue();
            }
            final String stringExtra = intent.getStringExtra("INAPP_PURCHASE_DATA");
            final String stringExtra2 = intent.getStringExtra("INAPP_DATA_SIGNATURE");
            JSONObject jSONObject = new JSONObject();
            if (stringExtra != null) {
                try {
                    jSONObject = new JSONObject(stringExtra);
                } catch (Throwable th) {
                    C1150cy.m19606a("StreamingEventFrame", "Failed to log event: Flurry.purchase", th);
                    return;
                }
            }
            final String optString = jSONObject.optString("productId");
            final String optString2 = jSONObject.optString("orderId");
            if (i == -1 && i2 == 0) {
                C1093bt.m19756a(C1038b.m19815a(), optString, new C1093bt.AbstractC1096a() { // from class: com.flurry.sdk.gm.1
                    @Override // com.flurry.sdk.C1093bt.AbstractC1096a
                    /* renamed from: a */
                    public final void mo19357a(int i3, C1093bt.C1099c cVar) {
                        if (cVar != null) {
                            double d = cVar.f2476b;
                            Double.isNaN(d);
                            double d2 = d / 1000000.0d;
                            HashMap hashMap = new HashMap();
                            if (map.size() > 10) {
                                hashMap.put("fl.parameter.limit.exceeded", String.valueOf(map.size()));
                                map.clear();
                            }
                            hashMap.put("fl.Quantity", "1");
                            hashMap.put("fl.ProductID", optString);
                            hashMap.put("fl.Price", String.format(Locale.ENGLISH, "%1$.2f", Double.valueOf(d2)));
                            hashMap.put("fl.Currency", cVar.f2477c);
                            hashMap.put("fl.ProductName", cVar.f2478d);
                            hashMap.put("fl.ProductType", cVar.f2475a);
                            hashMap.put("fl.TransactionIdentifier", optString2);
                            hashMap.put("fl.OrderJSON", stringExtra);
                            hashMap.put("fl.OrderJSONSignature", stringExtra2);
                            hashMap.put("fl.StoreId", "2");
                            hashMap.put("fl.Receipt", stringExtra2 + IOUtils.LINE_SEPARATOR_UNIX + stringExtra);
                            C1304gm.m19358b(map, hashMap, j, j2, new ArrayList());
                            return;
                        }
                        C1150cy.m19601b("StreamingEventFrame", "Failed to load SKU Details from Google for '" + optString + "'. Result: " + i3);
                    }
                });
                return;
            }
            C1150cy.m19601b("StreamingEventFrame", "Invalid logPayment call. resultCode:" + i + ", responseCode:" + i2 + ", purchaseData:" + stringExtra + ", dataSignature:" + stringExtra2);
        }
    }

    /* renamed from: a */
    public static FlurryEventRecordStatus m19361a(String str, String str2, int i, double d, String str3, String str4, Map<String, String> map, long j, long j2) {
        HashMap hashMap = new HashMap();
        if (map.size() > 10) {
            hashMap.put("fl.parameter.limit.exceeded", String.valueOf(map.size()));
            map.clear();
        }
        try {
            hashMap.put("fl.ProductName", str);
            hashMap.put("fl.ProductID", str2);
            hashMap.put("fl.Quantity", String.valueOf(i));
            hashMap.put("fl.Price", String.format(Locale.ENGLISH, "%1$.2f", Double.valueOf(d)));
            hashMap.put("fl.Currency", str3);
            hashMap.put("fl.TransactionIdentifier", str4);
            return m19358b(map, hashMap, j, j2, new ArrayList());
        } catch (Throwable th) {
            C1150cy.m19606a("StreamingEventFrame", "Failed to log event: Flurry.purchase", th);
            return FlurryEventRecordStatus.kFlurryEventRecorded;
        }
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: a */
    public final EnumC1395jo mo19325a() {
        return EnumC1395jo.ANALYTICS_EVENT;
    }

    /* renamed from: a */
    public static C1304gm m19362a(String str, int i, Map<String, String> map, Map<String, String> map2, long j, long j2) {
        return new C1304gm(new C1306gn(str, i, map, map2, j, SystemClock.elapsedRealtime(), j2));
    }
}
