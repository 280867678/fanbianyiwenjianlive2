package com.umeng.commonsdk.service;

import android.content.Context;
import com.umeng.commonsdk.utils.UMUtils;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes2.dex */
public class UMGlobalContext {

    /* renamed from: a */
    public Context f34624a;

    /* renamed from: b */
    public int f34625b;

    /* renamed from: c */
    public String f34626c;

    /* renamed from: d */
    public String f34627d;

    /* renamed from: e */
    public String f34628e;

    /* renamed from: f */
    public String f34629f;

    /* renamed from: g */
    public boolean f34630g;

    /* renamed from: h */
    public String f34631h;

    /* renamed from: i */
    public String f34632i;

    /* renamed from: j */
    public boolean f34633j;

    /* renamed from: com.umeng.commonsdk.service.UMGlobalContext$a */
    /* loaded from: classes2.dex */
    public static class C5044a {

        /* renamed from: a */
        public Context f34634a;

        /* renamed from: b */
        public int f34635b;

        /* renamed from: c */
        public String f34636c;

        /* renamed from: d */
        public String f34637d;

        /* renamed from: e */
        public String f34638e;

        /* renamed from: f */
        public String f34639f;

        /* renamed from: g */
        public boolean f34640g;

        /* renamed from: h */
        public String f34641h;

        /* renamed from: i */
        public String f34642i;

        /* renamed from: j */
        public boolean f34643j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.service.UMGlobalContext$b */
    /* loaded from: classes2.dex */
    public static class C5045b {

        /* renamed from: a */
        public static final UMGlobalContext f34644a = new UMGlobalContext();
    }

    /* renamed from: a */
    public static UMGlobalContext m6795a(C5044a aVar) {
        m6794b();
        C5045b.f34644a.f34625b = aVar.f34635b;
        C5045b.f34644a.f34626c = aVar.f34636c;
        C5045b.f34644a.f34627d = aVar.f34637d;
        C5045b.f34644a.f34628e = aVar.f34638e;
        C5045b.f34644a.f34629f = aVar.f34639f;
        C5045b.f34644a.f34630g = aVar.f34640g;
        C5045b.f34644a.f34631h = aVar.f34641h;
        C5045b.f34644a.f34632i = aVar.f34642i;
        C5045b.f34644a.f34633j = aVar.f34643j;
        if (aVar.f34634a != null) {
            C5045b.f34644a.f34624a = aVar.f34634a.getApplicationContext();
        }
        return C5045b.f34644a;
    }

    /* renamed from: b */
    public static UMGlobalContext m6794b() {
        return C5045b.f34644a;
    }

    public String toString() {
        if (C5045b.f34644a.f34624a == null) {
            return "uninitialized.";
        }
        StringBuilder sb = new StringBuilder("[");
        sb.append("devType:" + this.f34625b + ",");
        sb.append("appkey:" + this.f34627d + ",");
        sb.append("channel:" + this.f34628e + ",");
        sb.append("procName:" + this.f34631h + "]");
        return sb.toString();
    }

    public UMGlobalContext() {
        this.f34631h = IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN;
    }

    /* renamed from: b */
    public boolean m6793b(Context context) {
        if (context != null && C5045b.f34644a.f34624a == null) {
            return UMUtils.m6316i(context.getApplicationContext());
        }
        return C5045b.f34644a.f34633j;
    }

    /* renamed from: a */
    public static Context m6796a(Context context) {
        if (context == null) {
            return C5045b.f34644a.f34624a;
        }
        Context context2 = C5045b.f34644a.f34624a;
        return context2 != null ? context2 : context.getApplicationContext();
    }

    /* renamed from: a */
    public String m6797a() {
        return this.f34632i;
    }
}
