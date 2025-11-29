package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.CharIterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlin.ranges.CharProgressionIterator */
/* loaded from: classes.dex */
public final class ProgressionIterators extends CharIterator {

    /* renamed from: a */
    public final int f40625a;

    /* renamed from: b */
    public boolean f40626b;

    /* renamed from: c */
    public int f40627c;

    /* renamed from: d */
    public final int f40628d;

    public ProgressionIterators(char c, char c2, int i) {
        this.f40628d = i;
        this.f40625a = c2;
        boolean z = true;
        if (this.f40628d <= 0 ? Intrinsics.m3936a(c, c2) < 0 : Intrinsics.m3936a(c, c2) > 0) {
            z = false;
        }
        this.f40626b = z;
        this.f40627c = !this.f40626b ? this.f40625a : c;
    }

    @Override // kotlin.collections.CharIterator
    /* renamed from: a */
    public char mo3668a() {
        int i = this.f40627c;
        if (i != this.f40625a) {
            this.f40627c = this.f40628d + i;
        } else if (this.f40626b) {
            this.f40626b = false;
        } else {
            throw new NoSuchElementException();
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40626b;
    }
}
