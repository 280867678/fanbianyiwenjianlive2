package com.opensource.svgaplayer.p306a;

import android.graphics.Canvas;
import android.widget.ImageView;
import com.opensource.svgaplayer.C11190i;
import com.opensource.svgaplayer.entities.C11173f;
import com.opensource.svgaplayer.entities.C11174g;
import com.opensource.svgaplayer.p307b.C11162d;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.text.C19769o;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001f\u0010\u0013\u001a\f\u0012\b\u0012\u00060\u0015R\u00020\u00000\u00142\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, m10020e = {"Lcom/opensource/svgaplayer/drawer/SGVADrawer;", "", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "(Lcom/opensource/svgaplayer/SVGAVideoEntity;)V", "scaleInfo", "Lcom/opensource/svgaplayer/utils/SVGAScaleInfo;", "getScaleInfo", "()Lcom/opensource/svgaplayer/utils/SVGAScaleInfo;", "getVideoItem", "()Lcom/opensource/svgaplayer/SVGAVideoEntity;", "drawFrame", "", "canvas", "Landroid/graphics/Canvas;", "frameIndex", "", "scaleType", "Landroid/widget/ImageView$ScaleType;", "requestFrameSprites", "", "Lcom/opensource/svgaplayer/drawer/SGVADrawer$SVGADrawerSprite;", "requestFrameSprites$library_release", "SVGADrawerSprite", "library_release"})
/* renamed from: com.opensource.svgaplayer.a.a */
/* loaded from: classes4.dex */
public class C11153a {
    @AbstractC21186d

    /* renamed from: a */
    private final C11162d f38124a = new C11162d();
    @AbstractC21186d

    /* renamed from: b */
    private final C11190i f38125b;

    public C11153a(@AbstractC21186d C11190i videoItem) {
        C19563ae.m10736f(videoItem, "videoItem");
        this.f38125b = videoItem;
    }

    @AbstractC21186d
    /* renamed from: b */
    public final C11190i m34524b() {
        return this.f38125b;
    }

    @AbstractC21186d
    /* renamed from: a */
    public final C11162d m34526a() {
        return this.f38124a;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, m10020e = {"Lcom/opensource/svgaplayer/drawer/SGVADrawer$SVGADrawerSprite;", "", "matteKey", "", "imageKey", "frameEntity", "Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteFrameEntity;", "(Lcom/opensource/svgaplayer/drawer/SGVADrawer;Ljava/lang/String;Ljava/lang/String;Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteFrameEntity;)V", "getFrameEntity", "()Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteFrameEntity;", "getImageKey", "()Ljava/lang/String;", "getMatteKey", "library_release"})
    /* renamed from: com.opensource.svgaplayer.a.a$a */
    /* loaded from: classes4.dex */
    public final class C11154a {

        /* renamed from: a */
        final /* synthetic */ C11153a f38126a;
        @AbstractC21187e

        /* renamed from: b */
        private final String f38127b;
        @AbstractC21187e

        /* renamed from: c */
        private final String f38128c;
        @AbstractC21186d

        /* renamed from: d */
        private final C11174g f38129d;

        public C11154a(C11153a aVar, @AbstractC21187e String str, @AbstractC21187e String str2, @AbstractC21186d C11174g frameEntity) {
            C19563ae.m10736f(frameEntity, "frameEntity");
            this.f38126a = aVar;
            this.f38127b = str;
            this.f38128c = str2;
            this.f38129d = frameEntity;
        }

        @AbstractC21187e
        /* renamed from: a */
        public final String m34523a() {
            return this.f38127b;
        }

        @AbstractC21187e
        /* renamed from: b */
        public final String m34522b() {
            return this.f38128c;
        }

        @AbstractC21186d
        /* renamed from: c */
        public final C11174g m34521c() {
            return this.f38129d;
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public final List<C11154a> m34525a(int i) {
        String a;
        ArrayList arrayList = new ArrayList();
        for (C11173f fVar : this.f38125b.m34311e()) {
            C11154a aVar = null;
            if (i >= 0 && i < fVar.m34417c().size() && (a = fVar.m34419a()) != null && (C19769o.m9754c(a, ".matte", false, 2, (Object) null) || fVar.m34417c().get(i).m34416a() > 0.0d)) {
                aVar = new C11154a(this, fVar.m34418b(), fVar.m34419a(), fVar.m34417c().get(i));
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void mo34519a(@AbstractC21186d Canvas canvas, int i, @AbstractC21186d ImageView.ScaleType scaleType) {
        C19563ae.m10736f(canvas, "canvas");
        C19563ae.m10736f(scaleType, "scaleType");
        this.f38124a.m34487a(canvas.getWidth(), canvas.getHeight(), (float) this.f38125b.m34319b().m34491c(), (float) this.f38125b.m34319b().m34490d(), scaleType);
    }
}
