package androidx.p043f.p044a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import com.alipay.sdk.util.C1705g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* renamed from: androidx.f.a.a */
/* loaded from: classes.dex */
public final class LocalBroadcastManager {

    /* renamed from: a */
    static final int f6366a = 1;

    /* renamed from: b */
    private static final String f6367b = "LocalBroadcastManager";

    /* renamed from: c */
    private static final boolean f6368c = false;

    /* renamed from: i */
    private static final Object f6369i = new Object();

    /* renamed from: j */
    private static LocalBroadcastManager f6370j;

    /* renamed from: d */
    private final Context f6371d;

    /* renamed from: e */
    private final HashMap<BroadcastReceiver, ArrayList<C0691b>> f6372e = new HashMap<>();

    /* renamed from: f */
    private final HashMap<String, ArrayList<C0691b>> f6373f = new HashMap<>();

    /* renamed from: g */
    private final ArrayList<C0690a> f6374g = new ArrayList<>();

    /* renamed from: h */
    private final Handler f6375h;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LocalBroadcastManager.java */
    /* renamed from: androidx.f.a.a$b */
    /* loaded from: classes.dex */
    public static final class C0691b {

        /* renamed from: a */
        final IntentFilter f6379a;

        /* renamed from: b */
        final BroadcastReceiver f6380b;

        /* renamed from: c */
        boolean f6381c;

        /* renamed from: d */
        boolean f6382d;

        C0691b(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f6379a = intentFilter;
            this.f6380b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f6380b);
            sb.append(" filter=");
            sb.append(this.f6379a);
            if (this.f6382d) {
                sb.append(" DEAD");
            }
            sb.append(C1705g.f11538d);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LocalBroadcastManager.java */
    /* renamed from: androidx.f.a.a$a */
    /* loaded from: classes.dex */
    public static final class C0690a {

        /* renamed from: a */
        final Intent f6377a;

        /* renamed from: b */
        final ArrayList<C0691b> f6378b;

        C0690a(Intent intent, ArrayList<C0691b> arrayList) {
            this.f6377a = intent;
            this.f6378b = arrayList;
        }
    }

    @NonNull
    /* renamed from: a */
    public static LocalBroadcastManager m37804a(@NonNull Context context) {
        LocalBroadcastManager aVar;
        synchronized (f6369i) {
            if (f6370j == null) {
                f6370j = new LocalBroadcastManager(context.getApplicationContext());
            }
            aVar = f6370j;
        }
        return aVar;
    }

    private LocalBroadcastManager(Context context) {
        this.f6371d = context;
        this.f6375h = new Handler(context.getMainLooper()) { // from class: androidx.f.a.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    LocalBroadcastManager.this.m37807a();
                }
            }
        };
    }

    /* renamed from: a */
    public void m37805a(@NonNull BroadcastReceiver broadcastReceiver, @NonNull IntentFilter intentFilter) {
        synchronized (this.f6372e) {
            C0691b bVar = new C0691b(intentFilter, broadcastReceiver);
            ArrayList<C0691b> arrayList = this.f6372e.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.f6372e.put(broadcastReceiver, arrayList);
            }
            arrayList.add(bVar);
            for (int i = 0; i < intentFilter.countActions(); i++) {
                String action = intentFilter.getAction(i);
                ArrayList<C0691b> arrayList2 = this.f6373f.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.f6373f.put(action, arrayList2);
                }
                arrayList2.add(bVar);
            }
        }
    }

    /* renamed from: a */
    public void m37806a(@NonNull BroadcastReceiver broadcastReceiver) {
        synchronized (this.f6372e) {
            ArrayList<C0691b> remove = this.f6372e.remove(broadcastReceiver);
            if (remove != null) {
                for (int size = remove.size() - 1; size >= 0; size--) {
                    C0691b bVar = remove.get(size);
                    bVar.f6382d = true;
                    for (int i = 0; i < bVar.f6379a.countActions(); i++) {
                        String action = bVar.f6379a.getAction(i);
                        ArrayList<C0691b> arrayList = this.f6373f.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                C0691b bVar2 = arrayList.get(size2);
                                if (bVar2.f6380b == broadcastReceiver) {
                                    bVar2.f6382d = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.f6373f.remove(action);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m37803a(@NonNull Intent intent) {
        int i;
        String str;
        synchronized (this.f6372e) {
            String action = intent.getAction();
            String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f6371d.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z = (intent.getFlags() & 8) != 0;
            if (z) {
                Log.v(f6367b, "Resolving type " + resolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
            }
            ArrayList<C0691b> arrayList = this.f6373f.get(intent.getAction());
            if (arrayList != null) {
                if (z) {
                    Log.v(f6367b, "Action list: " + arrayList);
                }
                ArrayList arrayList2 = null;
                for (int i2 = 0; i2 < arrayList.size(); i2 = i + 1) {
                    C0691b bVar = arrayList.get(i2);
                    if (z) {
                        Log.v(f6367b, "Matching against filter " + bVar.f6379a);
                    }
                    if (!bVar.f6381c) {
                        action = action;
                        arrayList2 = arrayList2;
                        i = i2;
                        arrayList = arrayList;
                        resolveTypeIfNeeded = resolveTypeIfNeeded;
                        int match = bVar.f6379a.match(action, resolveTypeIfNeeded, scheme, data, categories, f6367b);
                        if (match >= 0) {
                            if (z) {
                                Log.v(f6367b, "  Filter matched!  match=0x" + Integer.toHexString(match));
                            }
                            arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                            arrayList2.add(bVar);
                            bVar.f6381c = true;
                        } else if (z) {
                            switch (match) {
                                case -4:
                                    str = "category";
                                    break;
                                case -3:
                                    str = "action";
                                    break;
                                case -2:
                                    str = "data";
                                    break;
                                case -1:
                                    str = "type";
                                    break;
                                default:
                                    str = "unknown reason";
                                    break;
                            }
                            Log.v(f6367b, "  Filter did not match: " + str);
                        }
                    } else if (z) {
                        Log.v(f6367b, "  Filter's target already added");
                        i = i2;
                        arrayList = arrayList;
                        action = action;
                        resolveTypeIfNeeded = resolveTypeIfNeeded;
                        arrayList2 = arrayList2;
                    } else {
                        i = i2;
                        arrayList = arrayList;
                        action = action;
                        resolveTypeIfNeeded = resolveTypeIfNeeded;
                        arrayList2 = arrayList2;
                    }
                }
                if (arrayList2 != null) {
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        ((C0691b) arrayList2.get(i3)).f6381c = false;
                    }
                    this.f6374g.add(new C0690a(intent, arrayList2));
                    if (!this.f6375h.hasMessages(1)) {
                        this.f6375h.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: b */
    public void m37802b(@NonNull Intent intent) {
        if (m37803a(intent)) {
            m37807a();
        }
    }

    /* renamed from: a */
    void m37807a() {
        C0690a[] aVarArr;
        while (true) {
            synchronized (this.f6372e) {
                int size = this.f6374g.size();
                if (size > 0) {
                    aVarArr = new C0690a[size];
                    this.f6374g.toArray(aVarArr);
                    this.f6374g.clear();
                } else {
                    return;
                }
            }
            for (C0690a aVar : aVarArr) {
                int size2 = aVar.f6378b.size();
                for (int i = 0; i < size2; i++) {
                    C0691b bVar = aVar.f6378b.get(i);
                    if (!bVar.f6382d) {
                        bVar.f6380b.onReceive(this.f6371d, aVar.f6377a);
                    }
                }
            }
        }
    }
}
