package de.robv.android.xposed;

import de.robv.android.xposed.callbacks.IXUnhook;
import de.robv.android.xposed.callbacks.XCallback;
import java.lang.reflect.Member;

/* loaded from: classes2.dex */
public abstract class XC_MethodHook extends XCallback {

    /* loaded from: classes2.dex */
    public static final class MethodHookParam extends XCallback.Param {

        /* renamed from: b */
        public Member f35124b;

        /* renamed from: c */
        public Object[] f35125c;

        /* renamed from: d */
        public Object f35126d = null;

        /* renamed from: e */
        public Throwable f35127e = null;

        /* renamed from: f */
        public boolean f35128f = false;
        public Object thisObject;

        /* renamed from: a */
        public Object m6120a() {
            return this.f35126d;
        }

        /* renamed from: b */
        public Throwable m6117b() {
            return this.f35127e;
        }

        /* renamed from: c */
        public boolean m6116c() {
            return this.f35127e != null;
        }

        /* renamed from: a */
        public void m6119a(Object obj) {
            this.f35126d = obj;
            this.f35127e = null;
            this.f35128f = true;
        }

        /* renamed from: a */
        public void m6118a(Throwable th) {
            this.f35127e = th;
            this.f35126d = null;
            this.f35128f = true;
        }
    }

    /* loaded from: classes2.dex */
    public class Unhook implements IXUnhook<XC_MethodHook> {

        /* renamed from: a */
        public final Member f35129a;

        public Unhook(Member member) {
            this.f35129a = member;
        }
    }

    public XC_MethodHook() {
    }

    public void afterHookedMethod(MethodHookParam methodHookParam) throws Throwable {
    }

    public void beforeHookedMethod(MethodHookParam methodHookParam) throws Throwable {
    }

    public void callAfterHookedMethod(MethodHookParam methodHookParam) throws Throwable {
        afterHookedMethod(methodHookParam);
    }

    public void callBeforeHookedMethod(MethodHookParam methodHookParam) throws Throwable {
        beforeHookedMethod(methodHookParam);
    }

    public XC_MethodHook(int i) {
        super(i);
    }
}
