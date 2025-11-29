package com.google.android.exoplayer2.util;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.os.Build;
import com.google.android.exoplayer2.util.o0OOooO0;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

@TargetApi(19)
/* loaded from: classes3.dex */
public class o00OO000 implements o00OO00O, oo0oOO0 {
    public final String OooO0Oo;
    public final o0OOooO0 OooO0o;
    public final Path OooO00o = new Path();
    public final Path OooO0O0 = new Path();
    public final Path OooO0OO = new Path();
    public final List<o00OO00O> OooO0o0 = new ArrayList();

    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[o0OOooO0.OooO00o.values().length];
            OooO00o = iArr;
            try {
                iArr[o0OOooO0.OooO00o.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[o0OOooO0.OooO00o.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[o0OOooO0.OooO00o.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[o0OOooO0.OooO00o.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[o0OOooO0.OooO00o.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public o00OO000(o0OOooO0 o0ooooo0) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.OooO0Oo = o0ooooo0.OooO0OO();
            this.OooO0o = o0ooooo0;
            return;
        }
        throw new IllegalStateException("Merge paths are not supported pre-KitKat.");
    }

    public final void OooO00o() {
        for (int i = 0; i < this.OooO0o0.size(); i++) {
            this.OooO0OO.addPath(this.OooO0o0.get(i).getPath());
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public void OooO0O0(List<o00O0O00> list, List<o00O0O00> list2) {
        for (int i = 0; i < this.OooO0o0.size(); i++) {
            this.OooO0o0.get(i).OooO0O0(list, list2);
        }
    }

    @TargetApi(19)
    public final void OooO0OO(Path.Op op) {
        this.OooO0O0.reset();
        this.OooO00o.reset();
        for (int size = this.OooO0o0.size() - 1; size >= 1; size--) {
            o00OO00O o00oo00o = this.OooO0o0.get(size);
            if (o00oo00o instanceof o00O0O0) {
                o00O0O0 o00o0o0 = (o00O0O0) o00oo00o;
                List<o00OO00O> OooO = o00o0o0.OooO();
                for (int size2 = OooO.size() - 1; size2 >= 0; size2--) {
                    Path path = OooO.get(size2).getPath();
                    path.transform(o00o0o0.OooOO0());
                    this.OooO0O0.addPath(path);
                }
            } else {
                this.OooO0O0.addPath(o00oo00o.getPath());
            }
        }
        o00OO00O o00oo00o2 = this.OooO0o0.get(0);
        if (o00oo00o2 instanceof o00O0O0) {
            o00O0O0 o00o0o02 = (o00O0O0) o00oo00o2;
            List<o00OO00O> OooO2 = o00o0o02.OooO();
            for (int i = 0; i < OooO2.size(); i++) {
                Path path2 = OooO2.get(i).getPath();
                path2.transform(o00o0o02.OooOO0());
                this.OooO00o.addPath(path2);
            }
        } else {
            this.OooO00o.set(o00oo00o2.getPath());
        }
        this.OooO0OO.op(this.OooO00o, this.OooO0O0, op);
    }

    @Override // com.google.android.exoplayer2.util.oo0oOO0
    public void OooO0o0(ListIterator<o00O0O00> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            o00O0O00 previous = listIterator.previous();
            if (previous instanceof o00OO00O) {
                this.OooO0o0.add((o00OO00O) previous);
                listIterator.remove();
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooO0Oo;
    }

    @Override // com.google.android.exoplayer2.util.o00OO00O
    public Path getPath() {
        this.OooO0OO.reset();
        if (this.OooO0o.OooO0Oo()) {
            return this.OooO0OO;
        }
        int i = OooO00o.OooO00o[this.OooO0o.OooO0O0().ordinal()];
        if (i == 1) {
            OooO00o();
        } else if (i == 2) {
            OooO0OO(Path.Op.UNION);
        } else if (i == 3) {
            OooO0OO(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            OooO0OO(Path.Op.INTERSECT);
        } else if (i == 5) {
            OooO0OO(Path.Op.XOR);
        }
        return this.OooO0OO;
    }
}
