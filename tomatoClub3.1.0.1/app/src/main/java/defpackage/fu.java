package defpackage;

import java.util.NoSuchElementException;
import kotlin.collections.u;

/* compiled from: ProgressionIterators.kt */
/* renamed from: fu  reason: default package */
/* loaded from: classes2.dex */
public final class fu extends u {
    private final int a;
    private boolean b;
    private int c;
    private final int d;

    public fu(int i, int i2, int i3) {
        this.d = i3;
        this.a = i2;
        boolean z = true;
        if (this.d <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.b = z;
        this.c = !this.b ? this.a : i;
    }

    @Override // kotlin.collections.u
    public int a() {
        int i = this.c;
        if (i != this.a) {
            this.c = this.d + i;
        } else if (this.b) {
            this.b = false;
        } else {
            throw new NoSuchElementException();
        }
        return i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b;
    }
}
