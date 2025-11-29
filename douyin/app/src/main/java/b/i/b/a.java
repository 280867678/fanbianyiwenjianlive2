package b.i.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import com.alipay.sdk.util.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* compiled from: LocalBroadcastManager.java */
/* loaded from: classes.dex */
public final class a {
    private static final String f = "LocalBroadcastManager";
    private static final boolean g = false;
    static final int h = 1;
    private static final Object i = new Object();
    private static a j;

    /* renamed from: a  reason: collision with root package name */
    private final Context f2510a;

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<BroadcastReceiver, ArrayList<c>> f2511b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, ArrayList<c>> f2512c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final ArrayList<b> f2513d = new ArrayList<>();
    private final Handler e;

    /* compiled from: LocalBroadcastManager.java */
    /* renamed from: b.i.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class HandlerC0082a extends Handler {
        HandlerC0082a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                a.this.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LocalBroadcastManager.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        final Intent f2515a;

        /* renamed from: b  reason: collision with root package name */
        final ArrayList<c> f2516b;

        b(Intent intent, ArrayList<c> arrayList) {
            this.f2515a = intent;
            this.f2516b = arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LocalBroadcastManager.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        final IntentFilter f2517a;

        /* renamed from: b  reason: collision with root package name */
        final BroadcastReceiver f2518b;

        /* renamed from: c  reason: collision with root package name */
        boolean f2519c;

        /* renamed from: d  reason: collision with root package name */
        boolean f2520d;

        c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f2517a = intentFilter;
            this.f2518b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f2518b);
            sb.append(" filter=");
            sb.append(this.f2517a);
            if (this.f2520d) {
                sb.append(" DEAD");
            }
            sb.append(g.f3195d);
            return sb.toString();
        }
    }

    private a(Context context) {
        this.f2510a = context;
        this.e = new HandlerC0082a(context.getMainLooper());
    }

    @NonNull
    public static a a(@NonNull Context context) {
        a aVar;
        synchronized (i) {
            if (j == null) {
                j = new a(context.getApplicationContext());
            }
            aVar = j;
        }
        return aVar;
    }

    public void b(@NonNull Intent intent) {
        if (a(intent)) {
            a();
        }
    }

    public void a(@NonNull BroadcastReceiver broadcastReceiver, @NonNull IntentFilter intentFilter) {
        synchronized (this.f2511b) {
            c cVar = new c(intentFilter, broadcastReceiver);
            ArrayList<c> arrayList = this.f2511b.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.f2511b.put(broadcastReceiver, arrayList);
            }
            arrayList.add(cVar);
            for (int i2 = 0; i2 < intentFilter.countActions(); i2++) {
                String action = intentFilter.getAction(i2);
                ArrayList<c> arrayList2 = this.f2512c.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.f2512c.put(action, arrayList2);
                }
                arrayList2.add(cVar);
            }
        }
    }

    public void a(@NonNull BroadcastReceiver broadcastReceiver) {
        synchronized (this.f2511b) {
            ArrayList<c> remove = this.f2511b.remove(broadcastReceiver);
            if (remove != null) {
                for (int size = remove.size() - 1; size >= 0; size--) {
                    c cVar = remove.get(size);
                    cVar.f2520d = true;
                    for (int i2 = 0; i2 < cVar.f2517a.countActions(); i2++) {
                        String action = cVar.f2517a.getAction(i2);
                        ArrayList<c> arrayList = this.f2512c.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = arrayList.get(size2);
                                if (cVar2.f2518b == broadcastReceiver) {
                                    cVar2.f2520d = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.f2512c.remove(action);
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean a(@NonNull Intent intent) {
        int i2;
        synchronized (this.f2511b) {
            String action = intent.getAction();
            String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f2510a.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z = (intent.getFlags() & 8) != 0;
            if (z) {
                Log.v(f, "Resolving type " + resolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
            }
            ArrayList<c> arrayList = this.f2512c.get(intent.getAction());
            if (arrayList != null) {
                if (z) {
                    Log.v(f, "Action list: " + arrayList);
                }
                ArrayList arrayList2 = null;
                for (int i3 = 0; i3 < arrayList.size(); i3 = i2 + 1) {
                    c cVar = arrayList.get(i3);
                    if (z) {
                        Log.v(f, "Matching against filter " + cVar.f2517a);
                    }
                    if (cVar.f2519c) {
                        if (z) {
                            Log.v(f, "  Filter's target already added");
                        }
                        i2 = i3;
                        arrayList = arrayList;
                        action = action;
                        resolveTypeIfNeeded = resolveTypeIfNeeded;
                        arrayList2 = arrayList2;
                    } else {
                        action = action;
                        arrayList2 = arrayList2;
                        i2 = i3;
                        arrayList = arrayList;
                        resolveTypeIfNeeded = resolveTypeIfNeeded;
                        int match = cVar.f2517a.match(action, resolveTypeIfNeeded, scheme, data, categories, f);
                        if (match >= 0) {
                            if (z) {
                                Log.v(f, "  Filter matched!  match=0x" + Integer.toHexString(match));
                            }
                            arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                            arrayList2.add(cVar);
                            cVar.f2519c = true;
                        } else if (z) {
                            String str = match != -4 ? match != -3 ? match != -2 ? match != -1 ? "unknown reason" : "type" : "data" : "action" : "category";
                            Log.v(f, "  Filter did not match: " + str);
                        }
                    }
                }
                if (arrayList2 != null) {
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        ((c) arrayList2.get(i4)).f2519c = false;
                    }
                    this.f2513d.add(new b(intent, arrayList2));
                    if (!this.e.hasMessages(1)) {
                        this.e.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    void a() {
        b[] bVarArr;
        while (true) {
            synchronized (this.f2511b) {
                int size = this.f2513d.size();
                if (size > 0) {
                    bVarArr = new b[size];
                    this.f2513d.toArray(bVarArr);
                    this.f2513d.clear();
                } else {
                    return;
                }
            }
            for (b bVar : bVarArr) {
                int size2 = bVar.f2516b.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    c cVar = bVar.f2516b.get(i2);
                    if (!cVar.f2520d) {
                        cVar.f2518b.onReceive(this.f2510a, bVar.f2515a);
                    }
                }
            }
        }
    }
}
