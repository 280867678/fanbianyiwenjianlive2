package com.flurry.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.android.vending.billing.IInAppBillingService;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.bt */
/* loaded from: classes.dex */
public final class C1093bt {

    /* renamed from: a */
    public static Object f2465a = new Object();

    /* renamed from: b */
    public static List<AbstractC1097b> f2466b = new ArrayList();

    /* renamed from: c */
    public static IInAppBillingService f2467c;

    /* renamed from: d */
    public static ServiceConnection f2468d;

    /* renamed from: com.flurry.sdk.bt$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1096a {
        /* renamed from: a */
        public abstract void mo19357a(int i, C1099c cVar);
    }

    /* renamed from: com.flurry.sdk.bt$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1097b {
        public AbstractC1097b() {
        }

        /* renamed from: a */
        public abstract void mo19749a(int i, IInAppBillingService iInAppBillingService);

        /* renamed from: b */
        public final void m19748b(final int i, final IInAppBillingService iInAppBillingService) {
            new Thread(new Runnable() { // from class: com.flurry.sdk.bt.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC1097b.this.mo19749a(i, iInAppBillingService);
                }
            }).start();
        }

        public /* synthetic */ AbstractC1097b(byte b) {
            this();
        }
    }

    /* renamed from: com.flurry.sdk.bt$c */
    /* loaded from: classes.dex */
    public static class C1099c {

        /* renamed from: a */
        public final String f2475a;

        /* renamed from: b */
        public final long f2476b;

        /* renamed from: c */
        public final String f2477c;

        /* renamed from: d */
        public final String f2478d;

        /* renamed from: e */
        public final String f2479e;

        /* renamed from: f */
        public final String f2480f;

        /* renamed from: g */
        public final String f2481g;

        /* renamed from: h */
        public final String f2482h;

        /* renamed from: i */
        public final String f2483i;

        public C1099c(String str, String str2) throws JSONException {
            this.f2479e = str;
            this.f2483i = str2;
            JSONObject jSONObject = new JSONObject(this.f2483i);
            this.f2480f = jSONObject.optString("productId");
            this.f2475a = jSONObject.optString("type");
            this.f2481g = jSONObject.optString("price");
            this.f2476b = jSONObject.optLong("price_amount_micros");
            this.f2477c = jSONObject.optString("price_currency_code");
            this.f2478d = jSONObject.optString("title");
            this.f2482h = jSONObject.optString("description");
        }

        public final String toString() {
            return "SkuDetails:" + this.f2483i;
        }
    }

    /* renamed from: b */
    public static C1099c m19752b(IInAppBillingService iInAppBillingService, Context context, String str, String str2) {
        Bundle bundle = new Bundle();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str2);
        bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
        try {
            Bundle skuDetails = iInAppBillingService.getSkuDetails(3, context.getPackageName(), str, bundle);
            if (skuDetails.containsKey("DETAILS_LIST")) {
                ArrayList<String> stringArrayList = skuDetails.getStringArrayList("DETAILS_LIST");
                if (stringArrayList.size() > 0) {
                    return new C1099c(str, stringArrayList.get(0));
                }
            }
            return null;
        } catch (RemoteException e) {
            C1150cy.m19606a("GooglePlayIap", "RemoteException getting SKU Details", e);
            return null;
        } catch (JSONException e2) {
            C1150cy.m19606a("GooglePlayIap", "JSONException parsing SKU Details", e2);
            return null;
        }
    }

    /* renamed from: a */
    public static void m19756a(final Context context, final String str, final AbstractC1096a aVar) {
        try {
            Class.forName("com.android.vending.billing.IInAppBillingService");
            C1150cy.m19609a(3, "GooglePlayIap", "Google play billing library is available");
            AbstractC1097b bVar = new AbstractC1097b() { // from class: com.flurry.sdk.bt.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super((byte) 0);
                }

                @Override // com.flurry.sdk.C1093bt.AbstractC1097b
                /* renamed from: a */
                public final void mo19749a(int i, IInAppBillingService iInAppBillingService) {
                    if (i == 0) {
                        C1099c b = C1093bt.m19752b(iInAppBillingService, context, "inapp", str);
                        if (b == null) {
                            b = C1093bt.m19752b(iInAppBillingService, context, "subs", str);
                        }
                        aVar.mo19357a(i, b);
                        return;
                    }
                    aVar.mo19357a(i, null);
                }
            };
            Boolean bool = Boolean.FALSE;
            synchronized (f2465a) {
                if (f2468d == null) {
                    f2468d = new ServiceConnection() { // from class: com.flurry.sdk.bt.2
                        @Override // android.content.ServiceConnection
                        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                            synchronized (C1093bt.f2465a) {
                                IInAppBillingService unused = C1093bt.f2467c = IInAppBillingService.Stub.asInterface(iBinder);
                                for (AbstractC1097b bVar2 : C1093bt.f2466b) {
                                    bVar2.m19748b(0, C1093bt.f2467c);
                                }
                                C1093bt.f2466b.clear();
                            }
                        }

                        @Override // android.content.ServiceConnection
                        public final void onServiceDisconnected(ComponentName componentName) {
                            synchronized (C1093bt.f2465a) {
                                ServiceConnection unused = C1093bt.f2468d = null;
                                IInAppBillingService unused2 = C1093bt.f2467c = null;
                                for (AbstractC1097b bVar2 : C1093bt.f2466b) {
                                    bVar2.m19748b(1, null);
                                }
                                C1093bt.f2466b.clear();
                            }
                        }
                    };
                    bool = Boolean.TRUE;
                }
                if (f2467c == null) {
                    f2466b.add(bVar);
                } else {
                    bVar.m19748b(0, f2467c);
                }
                if (bool.booleanValue()) {
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        bVar.m19748b(1, null);
                        f2468d = null;
                    } else {
                        context.bindService(intent, f2468d, 1);
                    }
                }
            }
        } catch (ClassNotFoundException e) {
            C1150cy.m19601b("GooglePlayIap", "Could not find google play billing library");
            e.printStackTrace();
        }
    }
}
