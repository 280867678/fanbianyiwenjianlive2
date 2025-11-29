package androidx.p040f.p041a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import com.alipay.sdk.util.C1493g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* renamed from: androidx.f.a.a */
/* loaded from: classes.dex */
public final class LocalBroadcastManager {

    /* renamed from: a */
    static final int f4919a = 1;

    /* renamed from: b */
    private static final String f4920b = "LocalBroadcastManager";

    /* renamed from: c */
    private static final boolean f4921c = false;

    /* renamed from: i */
    private static final Object f4922i = new Object();

    /* renamed from: j */
    private static LocalBroadcastManager f4923j;

    /* renamed from: d */
    private final Context f4924d;

    /* renamed from: e */
    private final HashMap<BroadcastReceiver, ArrayList<C0556b>> f4925e = new HashMap<>();

    /* renamed from: f */
    private final HashMap<String, ArrayList<C0556b>> f4926f = new HashMap<>();

    /* renamed from: g */
    private final ArrayList<C0555a> f4927g = new ArrayList<>();

    /* renamed from: h */
    private final Handler f4928h;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LocalBroadcastManager.java */
    /* renamed from: androidx.f.a.a$b */
    /* loaded from: classes.dex */
    public static final class C0556b {

        /* renamed from: a */
        final IntentFilter f4932a;

        /* renamed from: b */
        final BroadcastReceiver f4933b;

        /* renamed from: c */
        boolean f4934c;

        /* renamed from: d */
        boolean f4935d;

        C0556b(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f4932a = intentFilter;
            this.f4933b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f4933b);
            sb.append(" filter=");
            sb.append(this.f4932a);
            if (this.f4935d) {
                sb.append(" DEAD");
            }
            sb.append(C1493g.f10008d);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LocalBroadcastManager.java */
    /* renamed from: androidx.f.a.a$a */
    /* loaded from: classes.dex */
    public static final class C0555a {

        /* renamed from: a */
        final Intent f4930a;

        /* renamed from: b */
        final ArrayList<C0556b> f4931b;

        C0555a(Intent intent, ArrayList<C0556b> arrayList) {
            this.f4930a = intent;
            this.f4931b = arrayList;
        }
    }

    @NonNull
    /* renamed from: a */
    public static LocalBroadcastManager m34126a(@NonNull Context context) {
        LocalBroadcastManager aVar;
        synchronized (f4922i) {
            if (f4923j == null) {
                f4923j = new LocalBroadcastManager(context.getApplicationContext());
            }
            aVar = f4923j;
        }
        return aVar;
    }

    private LocalBroadcastManager(Context context) {
        this.f4924d = context;
        this.f4928h = new Handler(context.getMainLooper()) { // from class: androidx.f.a.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    LocalBroadcastManager.this.m34129a();
                }
            }
        };
    }

    /* renamed from: a */
    public void m34127a(@NonNull BroadcastReceiver broadcastReceiver, @NonNull IntentFilter intentFilter) {
        synchronized (this.f4925e) {
            C0556b bVar = new C0556b(intentFilter, broadcastReceiver);
            ArrayList<C0556b> arrayList = this.f4925e.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.f4925e.put(broadcastReceiver, arrayList);
            }
            arrayList.add(bVar);
            for (int i = 0; i < intentFilter.countActions(); i++) {
                String action = intentFilter.getAction(i);
                ArrayList<C0556b> arrayList2 = this.f4926f.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.f4926f.put(action, arrayList2);
                }
                arrayList2.add(bVar);
            }
        }
    }

    /* renamed from: a */
    public void m34128a(@NonNull BroadcastReceiver broadcastReceiver) {
        synchronized (this.f4925e) {
            ArrayList<C0556b> remove = this.f4925e.remove(broadcastReceiver);
            if (remove != null) {
                for (int size = remove.size() - 1; size >= 0; size--) {
                    C0556b bVar = remove.get(size);
                    bVar.f4935d = true;
                    for (int i = 0; i < bVar.f4932a.countActions(); i++) {
                        String action = bVar.f4932a.getAction(i);
                        ArrayList<C0556b> arrayList = this.f4926f.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                C0556b bVar2 = arrayList.get(size2);
                                if (bVar2.f4933b == broadcastReceiver) {
                                    bVar2.f4935d = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.f4926f.remove(action);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m34125a(@NonNull Intent intent) {
        int i;
        String str;
        synchronized (this.f4925e) {
            String action = intent.getAction();
            String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f4924d.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z = (intent.getFlags() & 8) != 0;
            if (z) {
                Log.v(f4920b, "Resolving type " + resolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
            }
            ArrayList<C0556b> arrayList = this.f4926f.get(intent.getAction());
            if (arrayList != null) {
                if (z) {
                    Log.v(f4920b, "Action list: " + arrayList);
                }
                ArrayList arrayList2 = null;
                for (int i2 = 0; i2 < arrayList.size(); i2 = i + 1) {
                    C0556b bVar = arrayList.get(i2);
                    if (z) {
                        Log.v(f4920b, "Matching against filter " + bVar.f4932a);
                    }
                    if (!bVar.f4934c) {
                        action = action;
                        arrayList2 = arrayList2;
                        i = i2;
                        arrayList = arrayList;
                        resolveTypeIfNeeded = resolveTypeIfNeeded;
                        int match = bVar.f4932a.match(action, resolveTypeIfNeeded, scheme, data, categories, f4920b);
                        if (match >= 0) {
                            if (z) {
                                Log.v(f4920b, "  Filter matched!  match=0x" + Integer.toHexString(match));
                            }
                            arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                            arrayList2.add(bVar);
                            bVar.f4934c = true;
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
                            Log.v(f4920b, "  Filter did not match: " + str);
                        }
                    } else if (z) {
                        Log.v(f4920b, "  Filter's target already added");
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
                        ((C0556b) arrayList2.get(i3)).f4934c = false;
                    }
                    this.f4927g.add(new C0555a(intent, arrayList2));
                    if (!this.f4928h.hasMessages(1)) {
                        this.f4928h.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: b */
    public void m34124b(@NonNull Intent intent) {
        if (m34125a(intent)) {
            m34129a();
        }
    }

    /* renamed from: a */
    void m34129a() {
        C0555a[] aVarArr;
        while (true) {
            synchronized (this.f4925e) {
                int size = this.f4927g.size();
                if (size > 0) {
                    aVarArr = new C0555a[size];
                    this.f4927g.toArray(aVarArr);
                    this.f4927g.clear();
                } else {
                    return;
                }
            }
            for (C0555a aVar : aVarArr) {
                int size2 = aVar.f4931b.size();
                for (int i = 0; i < size2; i++) {
                    C0556b bVar = aVar.f4931b.get(i);
                    if (!bVar.f4935d) {
                        bVar.f4933b.onReceive(this.f4924d, aVar.f4930a);
                    }
                }
            }
        }
    }
}
