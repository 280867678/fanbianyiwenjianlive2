package com.android.volley.toolbox;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.android.volley.C3109i;
import com.android.volley.C3112j;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.android.volley.toolbox.k */
/* loaded from: classes2.dex */
public class C3138k {

    /* renamed from: a */
    private final C3109i f9398a;

    /* renamed from: c */
    private final AbstractC3144b f9400c;

    /* renamed from: g */
    private Runnable f9404g;

    /* renamed from: b */
    private int f9399b = 100;

    /* renamed from: d */
    private final HashMap<String, C3143a> f9401d = new HashMap<>();

    /* renamed from: e */
    private final HashMap<String, C3143a> f9402e = new HashMap<>();

    /* renamed from: f */
    private final Handler f9403f = new Handler(Looper.getMainLooper());

    /* renamed from: com.android.volley.toolbox.k$b */
    /* loaded from: classes2.dex */
    public interface AbstractC3144b {
        /* renamed from: a */
        Bitmap m61616a(String str);

        /* renamed from: a */
        void m61615a(String str, Bitmap bitmap);
    }

    /* renamed from: com.android.volley.toolbox.k$d */
    /* loaded from: classes2.dex */
    public interface AbstractC3146d extends C3112j.AbstractC3113a {
        /* renamed from: a */
        void mo61609a(C3145c cVar, boolean z);
    }

    public C3138k(C3109i iVar, AbstractC3144b bVar) {
        this.f9398a = iVar;
        this.f9400c = bVar;
    }

    /* renamed from: a */
    public static AbstractC3146d m61636a(final ImageView imageView, final int i, final int i2) {
        return new AbstractC3146d() { // from class: com.android.volley.toolbox.k.1
            @Override // com.android.volley.C3112j.AbstractC3113a
            /* renamed from: a */
            public void mo61590a(VolleyError volleyError) {
                int i3 = i2;
                if (i3 != 0) {
                    imageView.setImageResource(i3);
                }
            }

            @Override // com.android.volley.toolbox.C3138k.AbstractC3146d
            /* renamed from: a */
            public void mo61609a(C3145c cVar, boolean z) {
                if (cVar.m61611b() != null) {
                    imageView.setImageBitmap(cVar.m61611b());
                    return;
                }
                int i3 = i;
                if (i3 != 0) {
                    imageView.setImageResource(i3);
                }
            }
        };
    }

    /* renamed from: a */
    public boolean m61633a(String str, int i, int i2) {
        m61638a();
        return this.f9400c.m61616a(m61625b(str, i, i2)) != null;
    }

    /* renamed from: a */
    public C3145c m61628a(String str, AbstractC3146d dVar) {
        return m61627a(str, dVar, 0, 0);
    }

    /* renamed from: a */
    public C3145c m61627a(String str, AbstractC3146d dVar, int i, int i2) {
        m61638a();
        String b = m61625b(str, i, i2);
        Bitmap a = this.f9400c.m61616a(b);
        if (a != null) {
            C3145c cVar = new C3145c(a, str, null, null);
            dVar.mo61609a(cVar, true);
            return cVar;
        }
        C3145c cVar2 = new C3145c(null, str, b, dVar);
        dVar.mo61609a(cVar2, true);
        C3143a aVar = this.f9401d.get(b);
        if (aVar != null) {
            aVar.m61619a(cVar2);
            return cVar2;
        }
        Request<Bitmap> a2 = m61632a(str, i, i2, b);
        this.f9398a.m61719a((Request) a2);
        this.f9401d.put(b, new C3143a(a2, cVar2));
        return cVar2;
    }

    /* renamed from: a */
    protected Request<Bitmap> m61632a(String str, int i, int i2, final String str2) {
        return new C3147l(str, new C3112j.AbstractC3114b<Bitmap>() { // from class: com.android.volley.toolbox.k.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo61588a(Bitmap bitmap) {
                C3138k.this.m61631a(str2, bitmap);
            }
        }, i, i2, Bitmap.Config.RGB_565, new C3112j.AbstractC3113a() { // from class: com.android.volley.toolbox.k.3
            @Override // com.android.volley.C3112j.AbstractC3113a
            /* renamed from: a */
            public void mo61590a(VolleyError volleyError) {
                C3138k.this.m61630a(str2, volleyError);
            }
        });
    }

    /* renamed from: a */
    public void m61637a(int i) {
        this.f9399b = i;
    }

    /* renamed from: a */
    protected void m61631a(String str, Bitmap bitmap) {
        this.f9400c.m61615a(str, bitmap);
        C3143a remove = this.f9401d.remove(str);
        if (remove != null) {
            remove.f9415c = bitmap;
            m61629a(str, remove);
        }
    }

    /* renamed from: a */
    protected void m61630a(String str, VolleyError volleyError) {
        C3143a remove = this.f9401d.remove(str);
        if (remove != null) {
            remove.m61622a(volleyError);
            m61629a(str, remove);
        }
    }

    /* renamed from: com.android.volley.toolbox.k$c */
    /* loaded from: classes2.dex */
    public class C3145c {

        /* renamed from: b */
        private Bitmap f9419b;

        /* renamed from: c */
        private final AbstractC3146d f9420c;

        /* renamed from: d */
        private final String f9421d;

        /* renamed from: e */
        private final String f9422e;

        public C3145c(Bitmap bitmap, String str, String str2, AbstractC3146d dVar) {
            this.f9419b = bitmap;
            this.f9422e = str;
            this.f9421d = str2;
            this.f9420c = dVar;
        }

        /* renamed from: a */
        public void m61614a() {
            if (this.f9420c != null) {
                C3143a aVar = (C3143a) C3138k.this.f9401d.get(this.f9421d);
                if (aVar == null) {
                    C3143a aVar2 = (C3143a) C3138k.this.f9402e.get(this.f9421d);
                    if (aVar2 != null) {
                        aVar2.m61617b(this);
                        if (aVar2.f9417e.size() == 0) {
                            C3138k.this.f9402e.remove(this.f9421d);
                        }
                    }
                } else if (aVar.m61617b(this)) {
                    C3138k.this.f9401d.remove(this.f9421d);
                }
            }
        }

        /* renamed from: b */
        public Bitmap m61611b() {
            return this.f9419b;
        }

        /* renamed from: c */
        public String m61610c() {
            return this.f9422e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.volley.toolbox.k$a */
    /* loaded from: classes2.dex */
    public class C3143a {

        /* renamed from: b */
        private final Request<?> f9414b;

        /* renamed from: c */
        private Bitmap f9415c;

        /* renamed from: d */
        private VolleyError f9416d;

        /* renamed from: e */
        private final LinkedList<C3145c> f9417e = new LinkedList<>();

        public C3143a(Request<?> request, C3145c cVar) {
            this.f9414b = request;
            this.f9417e.add(cVar);
        }

        /* renamed from: a */
        public void m61622a(VolleyError volleyError) {
            this.f9416d = volleyError;
        }

        /* renamed from: a */
        public VolleyError m61623a() {
            return this.f9416d;
        }

        /* renamed from: a */
        public void m61619a(C3145c cVar) {
            this.f9417e.add(cVar);
        }

        /* renamed from: b */
        public boolean m61617b(C3145c cVar) {
            this.f9417e.remove(cVar);
            if (this.f9417e.size() != 0) {
                return false;
            }
            this.f9414b.m61740i();
            return true;
        }
    }

    /* renamed from: a */
    private void m61629a(String str, C3143a aVar) {
        this.f9402e.put(str, aVar);
        if (this.f9404g == null) {
            this.f9404g = new Runnable() { // from class: com.android.volley.toolbox.k.4
                @Override // java.lang.Runnable
                public void run() {
                    for (C3143a aVar2 : C3138k.this.f9402e.values()) {
                        Iterator it2 = aVar2.f9417e.iterator();
                        while (it2.hasNext()) {
                            C3145c cVar = (C3145c) it2.next();
                            if (cVar.f9420c != null) {
                                if (aVar2.m61623a() == null) {
                                    cVar.f9419b = aVar2.f9415c;
                                    cVar.f9420c.mo61609a(cVar, false);
                                } else {
                                    cVar.f9420c.mo61590a(aVar2.m61623a());
                                }
                            }
                        }
                    }
                    C3138k.this.f9402e.clear();
                    C3138k.this.f9404g = null;
                }
            };
            this.f9403f.postDelayed(this.f9404g, this.f9399b);
        }
    }

    /* renamed from: a */
    private void m61638a() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ImageLoader must be invoked from the main thread.");
        }
    }

    /* renamed from: b */
    private static String m61625b(String str, int i, int i2) {
        StringBuilder sb = new StringBuilder(str.length() + 12);
        sb.append("#W");
        sb.append(i);
        sb.append("#H");
        sb.append(i2);
        sb.append(str);
        return sb.toString();
    }
}
