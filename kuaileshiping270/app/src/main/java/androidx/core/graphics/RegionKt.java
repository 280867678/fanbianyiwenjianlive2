package androidx.core.graphics;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RegionIterator;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class RegionKt {
    public static final Region and(Region region, Rect rect) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(rect, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
        Region region2 = new Region(region);
        region2.op(rect, Region.Op.INTERSECT);
        return region2;
    }

    public static final boolean contains(Region region, Point point) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(point, TtmlNode.TAG_P);
        return region.contains(point.x, point.y);
    }

    public static final void forEach(Region region, AbstractC2015wv<? super Rect, C2122zs> wvVar) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        RegionIterator regionIterator = new RegionIterator(region);
        while (true) {
            Rect rect = new Rect();
            if (regionIterator.next(rect)) {
                wvVar.invoke(rect);
            } else {
                return;
            }
        }
    }

    public static final Iterator<Rect> iterator(final Region region) {
        C1907tw.OooO0o0(region, "<this>");
        return new Iterator<Rect>() { // from class: androidx.core.graphics.RegionKt$iterator$1
            public boolean hasMore;
            public final RegionIterator iterator;
            public final Rect rect;

            {
                this.iterator = new RegionIterator(region);
                Rect rect = new Rect();
                this.rect = rect;
                this.hasMore = this.iterator.next(rect);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.hasMore;
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.Iterator
            public Rect next() {
                if (this.hasMore) {
                    Rect rect = new Rect(this.rect);
                    this.hasMore = this.iterator.next(this.rect);
                    return rect;
                }
                throw new IndexOutOfBoundsException();
            }
        };
    }

    public static final Region minus(Region region, Rect rect) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(rect, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
        Region region2 = new Region(region);
        region2.op(rect, Region.Op.DIFFERENCE);
        return region2;
    }

    public static final Region not(Region region) {
        C1907tw.OooO0o0(region, "<this>");
        Region region2 = new Region(region.getBounds());
        region2.op(region, Region.Op.DIFFERENCE);
        return region2;
    }

    /* renamed from: or */
    public static final Region m1092or(Region region, Rect rect) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(rect, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
        Region region2 = new Region(region);
        region2.union(rect);
        return region2;
    }

    public static final Region plus(Region region, Rect rect) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(rect, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
        Region region2 = new Region(region);
        region2.union(rect);
        return region2;
    }

    public static final Region unaryMinus(Region region) {
        C1907tw.OooO0o0(region, "<this>");
        Region region2 = new Region(region.getBounds());
        region2.op(region, Region.Op.DIFFERENCE);
        return region2;
    }

    public static final Region xor(Region region, Rect rect) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(rect, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
        Region region2 = new Region(region);
        region2.op(rect, Region.Op.XOR);
        return region2;
    }

    public static final Region and(Region region, Region region2) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(region2, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.INTERSECT);
        return region3;
    }

    public static final Region minus(Region region, Region region2) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(region2, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.DIFFERENCE);
        return region3;
    }

    /* renamed from: or */
    public static final Region m1091or(Region region, Region region2) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(region2, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.UNION);
        return region3;
    }

    public static final Region plus(Region region, Region region2) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(region2, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.UNION);
        return region3;
    }

    public static final Region xor(Region region, Region region2) {
        C1907tw.OooO0o0(region, "<this>");
        C1907tw.OooO0o0(region2, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
        Region region3 = new Region(region);
        region3.op(region2, Region.Op.XOR);
        return region3;
    }
}
