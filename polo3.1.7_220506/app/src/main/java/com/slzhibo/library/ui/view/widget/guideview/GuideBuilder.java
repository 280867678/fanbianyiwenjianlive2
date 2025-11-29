package com.slzhibo.library.ui.view.widget.guideview;

import android.graphics.Bitmap;
import android.support.annotation.IntRange;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.guideview.Component;
import p067e.slzhibo.library.ui.view.widget.guideview.Guide;

/* renamed from: com.slzhibo.library.ui.view.widget.guideview.GuideBuilder */
/* loaded from: classes2.dex */
public class GuideBuilder {

    /* renamed from: b */
    public boolean f8648b;

    /* renamed from: d */
    public AbstractC2898b f8650d;

    /* renamed from: e */
    public AbstractC2897a f8651e;

    /* renamed from: c */
    public List<Component> f8649c = new ArrayList();

    /* renamed from: a */
    public Configuration f8647a = new Configuration();

    /* renamed from: com.slzhibo.library.ui.view.widget.guideview.GuideBuilder$SlideState */
    /* loaded from: classes2.dex */
    public enum SlideState {
        UP,
        DOWN
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.guideview.GuideBuilder$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2897a {
        /* renamed from: a */
        void m13904a(SlideState slideState);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.guideview.GuideBuilder$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2898b {
        void onDismiss();

        void onShown();
    }

    /* renamed from: a */
    public GuideBuilder m13910a(@IntRange(from = 0, m21586to = 255) int i) {
        if (!this.f8648b) {
            if (i < 0 || i > 255) {
                i = 0;
            }
            this.f8647a.f8637j = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    /* renamed from: b */
    public GuideBuilder m13905b(int i) {
        if (!this.f8648b) {
            this.f8647a.f8641n = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    /* renamed from: a */
    public GuideBuilder m13908a(View view) {
        if (!this.f8648b) {
            this.f8647a.f8629b = view;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    /* renamed from: a */
    public GuideBuilder m13909a(Bitmap bitmap) {
        this.f8647a.f8630c = bitmap;
        return this;
    }

    /* renamed from: a */
    public GuideBuilder m13906a(Component cVar) {
        if (!this.f8648b) {
            this.f8649c.add(cVar);
            return this;
        }
        throw new BuildException("Already created, rebuild a new one.");
    }

    /* renamed from: a */
    public GuideBuilder m13907a(AbstractC2898b bVar) {
        if (!this.f8648b) {
            this.f8650d = bVar;
            return this;
        }
        throw new BuildException("Already created, rebuild a new one.");
    }

    /* renamed from: a */
    public Guide m13911a() {
        Guide eVar = new Guide();
        eVar.m2135a((Component[]) this.f8649c.toArray(new Component[this.f8649c.size()]));
        eVar.m2137a(this.f8647a);
        eVar.setCallback(this.f8650d);
        eVar.setOnSlideListener(this.f8651e);
        this.f8649c = null;
        this.f8647a = null;
        this.f8650d = null;
        this.f8648b = true;
        return eVar;
    }
}
