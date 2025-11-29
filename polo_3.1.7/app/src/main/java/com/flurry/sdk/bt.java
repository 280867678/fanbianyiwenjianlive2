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

/* loaded from: classes.dex */
public final class bt {

    /* renamed from: a  reason: collision with root package name */
    public static Object f1693a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static List<b> f1694b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public static IInAppBillingService f1695c;

    /* renamed from: d  reason: collision with root package name */
    public static ServiceConnection f1696d;

    /* loaded from: classes.dex */
    public static abstract class a {
        public abstract void a(int i2, c cVar);
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        public b() {
        }

        public abstract void a(int i2, IInAppBillingService iInAppBillingService);

        public final void b(final int i2, final IInAppBillingService iInAppBillingService) {
            new Thread(new Runnable() { // from class: com.flurry.sdk.bt.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.a(i2, iInAppBillingService);
                }
            }).start();
        }

        public /* synthetic */ b(byte b2) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f1703a;

        /* renamed from: b  reason: collision with root package name */
        public final long f1704b;

        /* renamed from: c  reason: collision with root package name */
        public final String f1705c;

        /* renamed from: d  reason: collision with root package name */
        public final String f1706d;

        /* renamed from: e  reason: collision with root package name */
        public final String f1707e;

        /* renamed from: f  reason: collision with root package name */
        public final String f1708f;

        /* renamed from: g  reason: collision with root package name */
        public final String f1709g;

        /* renamed from: h  reason: collision with root package name */
        public final String f1710h;

        /* renamed from: i  reason: collision with root package name */
        public final String f1711i;

        public c(String str, String str2) throws JSONException {
            this.f1707e = str;
            this.f1711i = str2;
            JSONObject jSONObject = new JSONObject(this.f1711i);
            this.f1708f = jSONObject.optString("productId");
            this.f1703a = jSONObject.optString("type");
            this.f1709g = jSONObject.optString("price");
            this.f1704b = jSONObject.optLong("price_amount_micros");
            this.f1705c = jSONObject.optString("price_currency_code");
            this.f1706d = jSONObject.optString("title");
            this.f1710h = jSONObject.optString("description");
        }

        public final String toString() {
            return "SkuDetails:" + this.f1711i;
        }
    }

    public static c b(IInAppBillingService iInAppBillingService, Context context, String str, String str2) {
        Bundle bundle = new Bundle();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str2);
        bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
        try {
            Bundle skuDetails = iInAppBillingService.getSkuDetails(3, context.getPackageName(), str, bundle);
            if (skuDetails.containsKey("DETAILS_LIST")) {
                ArrayList<String> stringArrayList = skuDetails.getStringArrayList("DETAILS_LIST");
                if (stringArrayList.size() > 0) {
                    return new c(str, stringArrayList.get(0));
                }
            }
            return null;
        } catch (RemoteException e2) {
            cy.a("GooglePlayIap", "RemoteException getting SKU Details", e2);
            return null;
        } catch (JSONException e3) {
            cy.a("GooglePlayIap", "JSONException parsing SKU Details", e3);
            return null;
        }
    }

    public static void a(final Context context, final String str, final a aVar) {
        try {
            Class.forName("com.android.vending.billing.IInAppBillingService");
            cy.a(3, "GooglePlayIap", "Google play billing library is available");
            b bVar = new b() { // from class: com.flurry.sdk.bt.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super((byte) 0);
                }

                @Override // com.flurry.sdk.bt.b
                public final void a(int i2, IInAppBillingService iInAppBillingService) {
                    if (i2 == 0) {
                        c b2 = bt.b(iInAppBillingService, context, "inapp", str);
                        if (b2 == null) {
                            b2 = bt.b(iInAppBillingService, context, "subs", str);
                        }
                        aVar.a(i2, b2);
                        return;
                    }
                    aVar.a(i2, null);
                }
            };
            Boolean bool = Boolean.FALSE;
            synchronized (f1693a) {
                if (f1696d == null) {
                    f1696d = new ServiceConnection() { // from class: com.flurry.sdk.bt.2
                        @Override // android.content.ServiceConnection
                        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                            synchronized (bt.f1693a) {
                                IInAppBillingService unused = bt.f1695c = IInAppBillingService.Stub.asInterface(iBinder);
                                for (b bVar2 : bt.f1694b) {
                                    bVar2.b(0, bt.f1695c);
                                }
                                bt.f1694b.clear();
                            }
                        }

                        @Override // android.content.ServiceConnection
                        public final void onServiceDisconnected(ComponentName componentName) {
                            synchronized (bt.f1693a) {
                                ServiceConnection unused = bt.f1696d = null;
                                IInAppBillingService unused2 = bt.f1695c = null;
                                for (b bVar2 : bt.f1694b) {
                                    bVar2.b(1, null);
                                }
                                bt.f1694b.clear();
                            }
                        }
                    };
                    bool = Boolean.TRUE;
                }
                if (f1695c == null) {
                    f1694b.add(bVar);
                } else {
                    bVar.b(0, f1695c);
                }
                if (bool.booleanValue()) {
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        bVar.b(1, null);
                        f1696d = null;
                    } else {
                        context.bindService(intent, f1696d, 1);
                    }
                }
            }
        } catch (ClassNotFoundException e2) {
            cy.b("GooglePlayIap", "Could not find google play billing library");
            e2.printStackTrace();
        }
    }
}
