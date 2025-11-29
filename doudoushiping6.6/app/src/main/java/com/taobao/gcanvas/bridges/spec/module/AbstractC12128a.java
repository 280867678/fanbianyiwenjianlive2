package com.taobao.gcanvas.bridges.spec.module;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.fasterxml.jackson.core.p165d.C4782a;
import com.taobao.gcanvas.GCanvasJNI;
import com.taobao.gcanvas.bridges.spec.bridge.AbstractC12125b;
import com.taobao.gcanvas.bridges.spec.bridge.AbstractC12126c;
import com.taobao.gcanvas.p344a.p345a.AbstractC12107a;
import com.taobao.gcanvas.p348b.C12118c;
import com.tomatolive.library.websocket.nvwebsocket.ConnectSocketParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: com.taobao.gcanvas.bridges.spec.module.a */
/* loaded from: classes5.dex */
public abstract class AbstractC12128a<JSCallback> implements IGBridgeModule<JSCallback> {

    /* renamed from: c */
    public static final String f41144c = "a";

    /* renamed from: d */
    protected HashMap<String, C12134b> f41145d = new HashMap<>();

    /* renamed from: e */
    protected HashMap<String, ArrayList<JSCallback>> f41146e = new HashMap<>();

    /* renamed from: f */
    protected AbstractC12107a f41147f;

    /* renamed from: a */
    public abstract Context mo31214a();

    /* renamed from: a */
    protected abstract void mo31211a(JSCallback jscallback, Object obj);

    /* renamed from: b */
    protected abstract AbstractC12125b mo31203b();

    /* renamed from: a */
    public void m31212a(AbstractC12107a aVar) {
        this.f41147f = aVar;
    }

    /* renamed from: com.taobao.gcanvas.bridges.spec.module.a$a */
    /* loaded from: classes5.dex */
    private static abstract class AbstractC12133a implements AbstractC12107a.AbstractC12108a {

        /* renamed from: a */
        private final Object f41174a;

        /* renamed from: i */
        final AtomicBoolean f41175i;

        /* renamed from: b */
        protected abstract void mo31198b(Bitmap bitmap);

        private AbstractC12133a() {
            this.f41174a = new Object();
            this.f41175i = new AtomicBoolean(false);
        }

        @Override // com.taobao.gcanvas.p344a.p345a.AbstractC12107a.AbstractC12108a
        /* renamed from: a */
        public void mo31201a(Bitmap bitmap) {
            mo31198b(bitmap);
            synchronized (this.f41174a) {
                this.f41174a.notifyAll();
                this.f41175i.set(true);
            }
        }

        @Override // com.taobao.gcanvas.p344a.p345a.AbstractC12107a.AbstractC12108a
        /* renamed from: a */
        public void mo31200a(Object obj) {
            synchronized (this.f41174a) {
                this.f41174a.notifyAll();
                this.f41175i.set(true);
            }
        }

        @Override // com.taobao.gcanvas.p344a.p345a.AbstractC12107a.AbstractC12108a
        /* renamed from: a */
        public void mo31202a() {
            synchronized (this.f41174a) {
                this.f41174a.notifyAll();
                this.f41175i.set(true);
            }
        }

        /* renamed from: b */
        protected void m31199b() {
            synchronized (this.f41174a) {
                while (!this.f41175i.get()) {
                    try {
                        this.f41174a.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
    /* renamed from: a */
    public void mo31207a(final String str, final String str2, final int i, final JSCallback jscallback) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                if (str2.startsWith("data:image")) {
                    Bitmap a = m31210a(str2.substring(str2.indexOf("base64,") + 7));
                    if (a != null) {
                        GCanvasJNI.bindTexture(str, a, 0, 3553, 0, 6408, 6408, 5121);
                    } else {
                        C12118c.m31270c("decode base64 texture failed,bitmap is null.");
                    }
                } else {
                    final AbstractC12126c b = mo31203b().mo31239b();
                    AbstractC12133a aVar = new AbstractC12133a() { // from class: com.taobao.gcanvas.bridges.spec.module.a.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super();
                        }

                        @Override // com.taobao.gcanvas.bridges.spec.module.AbstractC12128a.AbstractC12133a
                        /* renamed from: b */
                        protected void mo31198b(Bitmap bitmap) {
                            if (bitmap != null) {
                                GCanvasJNI.bindTexture(str, bitmap, i, 3553, 0, 6408, 6408, 5121);
                            } else {
                                C12118c.m31270c("bitmap is null in teximage2D.");
                            }
                            if (jscallback != null && bitmap != null) {
                                b.mo31232a("url", str2);
                                b.mo31235a("width", bitmap.getWidth());
                                b.mo31235a("height", bitmap.getHeight());
                            }
                        }
                    };
                    this.f41147f.mo31338a(mo31214a(), str2, aVar);
                    aVar.m31199b();
                    mo31211a((AbstractC12128a<JSCallback>) jscallback, b);
                }
            } catch (Throwable th) {
                C12118c.m31268c(f41144c, th.getMessage(), th);
            }
        }
    }

    @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
    /* renamed from: a */
    public void mo31213a(int i) {
        String str = "debug";
        if (i != 0) {
            if (i == 1) {
                str = "info";
            } else if (i == 2) {
                str = ConnectSocketParams.MESSAGE_WARN_TYPE;
            } else if (i == 3) {
                str = "error";
            }
        }
        GCanvasJNI.setLogLevel(str);
    }

    @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
    /* renamed from: a */
    public void mo31209a(final String str, final int i, final int i2, final int i3, final int i4, final int i5, final int i6, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                if (str2.startsWith("data:image")) {
                    Bitmap a = m31210a(str2.substring(str2.indexOf("base64,7")));
                    if (a != null) {
                        GCanvasJNI.texSubImage2D(str, a, 0, i, i2, i3, i4, i5, i6);
                    } else {
                        C12118c.m31270c("[texSubImage2D] decode base64 texture failed,bitmap is null.");
                    }
                } else {
                    AbstractC12133a aVar = new AbstractC12133a() { // from class: com.taobao.gcanvas.bridges.spec.module.a.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super();
                        }

                        @Override // com.taobao.gcanvas.bridges.spec.module.AbstractC12128a.AbstractC12133a
                        /* renamed from: b */
                        protected void mo31198b(Bitmap bitmap) {
                            if (bitmap != null) {
                                C12118c.m31270c("[texSubImage2D] start to bindtexture in 3dmodule.");
                                GCanvasJNI.texSubImage2D(str, bitmap, 0, i, i2, i3, i4, i5, i6);
                                return;
                            }
                            C12118c.m31270c("[texSubImage2D] bitmap is null.");
                        }
                    };
                    this.f41147f.mo31338a(mo31214a(), str2, aVar);
                    aVar.m31199b();
                }
            } catch (Throwable th) {
                C12118c.m31268c(f41144c, th.getMessage(), th);
            }
        }
    }

    @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
    /* renamed from: a */
    public void mo31208a(final String str, final int i, final int i2, final int i3, final int i4, final int i5, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                if (str2.startsWith("data:image")) {
                    Bitmap a = m31210a(str2.substring(str2.indexOf("base64,") + 7));
                    if (a != null) {
                        GCanvasJNI.bindTexture(str, a, 0, i, i2, i3, i4, i5);
                    } else {
                        C12118c.m31270c("decode base64 texture failed,bitmap is null.");
                    }
                } else {
                    AbstractC12133a aVar = new AbstractC12133a() { // from class: com.taobao.gcanvas.bridges.spec.module.a.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super();
                        }

                        @Override // com.taobao.gcanvas.bridges.spec.module.AbstractC12128a.AbstractC12133a
                        /* renamed from: b */
                        protected void mo31198b(Bitmap bitmap) {
                            if (bitmap != null) {
                                GCanvasJNI.bindTexture(str, bitmap, 0, i, i2, i3, i4, i5);
                            } else {
                                C12118c.m31270c("bitmap is null in teximage2D.");
                            }
                        }
                    };
                    this.f41147f.mo31338a(mo31214a(), str2, aVar);
                    aVar.m31199b();
                }
            } catch (Throwable th) {
                C12118c.m31268c(f41144c, th.getMessage(), th);
            }
        }
    }

    @Override // com.taobao.gcanvas.bridges.spec.module.IGBridgeModule
    /* renamed from: a */
    public void mo31206a(JSONArray jSONArray, final JSCallback jscallback) {
        AbstractC12126c b = mo31203b().mo31239b();
        if (jSONArray == null || jSONArray.length() != 2) {
            b.mo31232a("error", "invalid input param. specify an json array which length is 2, and index 0 is url to load, index 1 is image id.");
            mo31211a((AbstractC12128a<JSCallback>) jscallback, b);
            return;
        }
        try {
            final String string = jSONArray.getString(0);
            final int i = jSONArray.getInt(1);
            if (TextUtils.isEmpty(string)) {
                b.mo31232a("error", "invalid input param. specify an json array which length is 2, and index 0 is url to load, index 1 is image id.");
                return;
            }
            try {
                final AbstractC12126c b2 = mo31203b().mo31239b();
                if (string.startsWith("data:image")) {
                    Bitmap a = m31210a(string.substring(string.indexOf("base64,") + 7));
                    if (a != null) {
                        b2.mo31235a("id", i);
                        b2.mo31232a("url", string);
                        b2.mo31235a("width", a.getWidth());
                        b2.mo31235a("height", a.getHeight());
                    } else {
                        b2.mo31232a("error", "process base64 failed,url=" + string);
                    }
                    mo31211a((AbstractC12128a<JSCallback>) jscallback, b2);
                    return;
                }
                C12134b bVar = this.f41145d.get(string);
                if (bVar == null) {
                    bVar = new C12134b();
                    this.f41145d.put(string, bVar);
                }
                if (bVar.f41182g.get() == -1) {
                    bVar.f41182g.set(256);
                    bVar.f41181f = i;
                    ArrayList<JSCallback> arrayList = this.f41146e.get(string);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        this.f41146e.put(string, arrayList);
                    }
                    arrayList.add(jscallback);
                    this.f41147f.mo31338a(mo31214a(), string, new AbstractC12107a.AbstractC12108a() { // from class: com.taobao.gcanvas.bridges.spec.module.a.4
                        @Override // com.taobao.gcanvas.p344a.p345a.AbstractC12107a.AbstractC12108a
                        /* renamed from: a */
                        public void mo31202a() {
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.taobao.gcanvas.p344a.p345a.AbstractC12107a.AbstractC12108a
                        /* renamed from: a */
                        public void mo31201a(Bitmap bitmap) {
                            if (bitmap != null) {
                                C12134b bVar2 = AbstractC12128a.this.f41145d.get(string);
                                bVar2.f41179d = bitmap.getWidth();
                                bVar2.f41180e = bitmap.getHeight();
                                b2.mo31235a("id", i);
                                b2.mo31232a("url", string);
                                b2.mo31235a("width", bVar2.f41179d);
                                b2.mo31235a("height", bVar2.f41180e);
                                bVar2.f41182g.set(512);
                                try {
                                    ArrayList<JSCallback> remove = AbstractC12128a.this.f41146e.remove(string);
                                    if (remove != null) {
                                        Iterator<JSCallback> it2 = remove.iterator();
                                        while (it2.hasNext()) {
                                            AbstractC12128a.this.mo31211a((AbstractC12128a) it2.next(), (Object) b2);
                                        }
                                    }
                                } catch (Throwable unused) {
                                    bVar2.f41182g.set(-1);
                                    AbstractC12128a.this.mo31211a((AbstractC12128a) jscallback, (Object) b2);
                                }
                            } else {
                                b2.mo31232a("error", "bitmap load failed");
                                try {
                                    ArrayList<JSCallback> remove2 = AbstractC12128a.this.f41146e.remove(string);
                                    if (remove2 != null) {
                                        Iterator<JSCallback> it3 = remove2.iterator();
                                        while (it3.hasNext()) {
                                            AbstractC12128a.this.mo31211a((AbstractC12128a) it3.next(), (Object) b2);
                                        }
                                    }
                                } catch (Throwable unused2) {
                                    AbstractC12128a.this.mo31211a((AbstractC12128a) jscallback, (Object) b2);
                                }
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.taobao.gcanvas.p344a.p345a.AbstractC12107a.AbstractC12108a
                        /* renamed from: a */
                        public void mo31200a(Object obj) {
                            b2.mo31232a("error", "bitmap load failed");
                            try {
                                ArrayList<JSCallback> remove = AbstractC12128a.this.f41146e.remove(string);
                                if (remove != null) {
                                    Iterator<JSCallback> it2 = remove.iterator();
                                    while (it2.hasNext()) {
                                        AbstractC12128a.this.mo31211a((AbstractC12128a) it2.next(), (Object) b2);
                                    }
                                }
                            } catch (Throwable unused) {
                                AbstractC12128a.this.mo31211a((AbstractC12128a) jscallback, (Object) b2);
                            }
                        }
                    });
                } else if (256 == bVar.f41182g.get()) {
                    ArrayList<JSCallback> arrayList2 = this.f41146e.get(string);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                        this.f41146e.put(string, arrayList2);
                    }
                    arrayList2.add(jscallback);
                } else if (512 == bVar.f41182g.get()) {
                    b2.mo31235a("id", i);
                    b2.mo31232a("url", string);
                    b2.mo31235a("width", bVar.f41179d);
                    b2.mo31235a("height", bVar.f41180e);
                    ArrayList<JSCallback> remove = this.f41146e.remove(string);
                    if (remove != null) {
                        Iterator<JSCallback> it2 = remove.iterator();
                        while (it2.hasNext()) {
                            it2.next();
                            mo31211a((AbstractC12128a<JSCallback>) jscallback, b2);
                        }
                    }
                    mo31211a((AbstractC12128a<JSCallback>) jscallback, b2);
                }
            } catch (Throwable th) {
                Log.e(f41144c, th.getMessage(), th);
            }
        } catch (JSONException e) {
            b.mo31232a("error", "invalid input param. specify an json array which length is 2, and index 0 is url to load, index 1 is image id.");
            String str = f41144c;
            C12118c.m31269c(str, "error parse preload image data:" + e.getMessage());
            mo31211a((AbstractC12128a<JSCallback>) jscallback, b);
        }
    }

    /* renamed from: a */
    public Bitmap m31210a(String str) {
        try {
            byte[] a = m31205a(str.getBytes());
            return BitmapFactory.decodeByteArray(a, 0, a.length);
        } catch (Throwable th) {
            String str2 = f41144c;
            Log.e(str2, "error in processing base64Texture,error=" + th);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m31205a(byte[] bArr) {
        return m31204a(bArr, bArr.length);
    }

    /* renamed from: a */
    public static byte[] m31204a(byte[] bArr, int i) {
        int i2;
        int i3 = (i / 4) * 3;
        if (i3 == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[i3];
        int i4 = 0;
        while (true) {
            byte b = bArr[i - 1];
            if (!(b == 10 || b == 13 || b == 32 || b == 9)) {
                if (b != 61) {
                    break;
                }
                i4++;
            }
            i--;
        }
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i; i8++) {
            byte b2 = bArr[i8];
            if (!(b2 == 10 || b2 == 13 || b2 == 32 || b2 == 9)) {
                if (b2 >= 65 && b2 <= 90) {
                    i2 = b2 + C4782a.f14069c;
                } else if (b2 >= 97 && b2 <= 122) {
                    i2 = b2 - 71;
                } else if (b2 >= 48 && b2 <= 57) {
                    i2 = b2 + 4;
                } else if (b2 == 43) {
                    i2 = 62;
                } else if (b2 != 47) {
                    return null;
                } else {
                    i2 = 63;
                }
                i5 = (i5 << 6) | ((byte) i2);
                if (i7 % 4 == 3) {
                    int i9 = i6 + 1;
                    bArr2[i6] = (byte) (i5 >> 16);
                    int i10 = i9 + 1;
                    bArr2[i9] = (byte) (i5 >> 8);
                    i6 = i10 + 1;
                    bArr2[i10] = (byte) i5;
                }
                i7++;
            }
        }
        if (i4 > 0) {
            int i11 = i5 << (i4 * 6);
            int i12 = i6 + 1;
            bArr2[i6] = (byte) (i11 >> 16);
            if (i4 == 1) {
                i6 = i12 + 1;
                bArr2[i12] = (byte) (i11 >> 8);
            } else {
                i6 = i12;
            }
        }
        byte[] bArr3 = new byte[i6];
        System.arraycopy(bArr2, 0, bArr3, 0, i6);
        return bArr3;
    }
}
