package cd;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.p019v4.util.ArrayMap;
import java.util.ArrayList;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22512 extends Drawable.ConstantState {
    int mChangingConfigurations;

    /* renamed from: ̖̖̗̙̖̖  reason: not valid java name and contains not printable characters */
    AnimatorSet f68339;

    /* renamed from: ̖̙̙̙̗̖  reason: not valid java name and contains not printable characters */
    C22369 f68340;

    /* renamed from: ̖̙̙̙̙̖  reason: not valid java name and contains not printable characters */
    ArrayMap<Animator, String> f68341;

    /* renamed from: ̙̖̙̖̙̖  reason: not valid java name and contains not printable characters */
    private ArrayList<Animator> f68342;

    public C22512(Context context, C22512 r4, Drawable.Callback callback, Resources resources) {
        if (r4 != null) {
            this.mChangingConfigurations = r4.mChangingConfigurations;
            C22369 r3 = r4.f68340;
            if (r3 != null) {
                Drawable.ConstantState constantState = r3.getConstantState();
                if (resources != null) {
                    this.f68340 = (C22369) constantState.newDrawable(resources);
                } else {
                    this.f68340 = (C22369) constantState.newDrawable();
                }
                this.f68340 = (C22369) this.f68340.mutate();
                this.f68340.setCallback(callback);
                this.f68340.setBounds(r4.f68340.getBounds());
                this.f68340.m69605(false);
            }
            ArrayList<Animator> arrayList = r4.f68342;
            if (arrayList != null) {
                int size = arrayList.size();
                this.f68342 = new ArrayList<>(size);
                this.f68341 = new ArrayMap<>(size);
                for (int i = 0; i < size; i++) {
                    Animator animator = r4.f68342.get(i);
                    Animator clone = animator.clone();
                    String str = r4.f68341.get(animator);
                    clone.setTarget(this.f68340.m72672(str));
                    this.f68342.add(clone);
                    this.f68341.put(clone, str);
                }
                m72912();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        throw new IllegalStateException(CryptoBox.decrypt("A8780C53471BC3A7F9429621CE539D7861D9741BDCF6BFB5A37711D3EE36062C0623F2B0B7406E62"));
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        throw new IllegalStateException(CryptoBox.decrypt("A8780C53471BC3A7F9429621CE539D7861D9741BDCF6BFB5A37711D3EE36062C0623F2B0B7406E62"));
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.mChangingConfigurations;
    }

    /* renamed from: ̖̙̖̙̗  reason: not valid java name and contains not printable characters */
    public void m72912() {
        if (this.f68339 == null) {
            this.f68339 = new AnimatorSet();
        }
        this.f68339.playTogether(this.f68342);
    }
}
