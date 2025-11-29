package com.slzhibo.library.utils.tinypinyin.ahocorasick.interval;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class IntervalNode {
    private List<Intervalable> intervals = new ArrayList();
    private IntervalNode left;
    private int point;
    private IntervalNode right;

    /* renamed from: com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.IntervalNode$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$utils$tinypinyin$ahocorasick$interval$IntervalNode$Direction = new int[Direction.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.IntervalNode.Direction.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$utils$tinypinyin$ahocorasick$interval$IntervalNode$Direction = r0;
            r0 = $SwitchMap$com$slzhibo$library$utils$tinypinyin$ahocorasick$interval$IntervalNode$Direction;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.IntervalNode.Direction.LEFT;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$utils$tinypinyin$ahocorasick$interval$IntervalNode$Direction;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.IntervalNode.Direction.RIGHT;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.IntervalNode.1.<clinit>():void");
        }
    }

    private enum Direction {
        LEFT,
        RIGHT
    }

    public IntervalNode(List<Intervalable> list) {
        this.point = determineMedian(list);
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        for (Intervalable intervalable : list) {
            if (intervalable.getEnd() < this.point) {
                arrayList.add(intervalable);
            } else if (intervalable.getStart() > this.point) {
                arrayList2.add(intervalable);
            } else {
                this.intervals.add(intervalable);
            }
        }
        if (arrayList.size() > null) {
            this.left = new IntervalNode(arrayList);
        }
        if (arrayList2.size() > null) {
            this.right = new IntervalNode(arrayList2);
        }
    }

    public int determineMedian(List<Intervalable> list) {
        int i = -1;
        int i2 = -1;
        for (Intervalable intervalable : list) {
            int start = intervalable.getStart();
            int end = intervalable.getEnd();
            if (i == -1 || start < i) {
                i = start;
            }
            if (i2 == -1 || end > i2) {
                i2 = end;
            }
        }
        return (i + i2) / 2;
    }

    public List<Intervalable> findOverlaps(Intervalable intervalable) {
        List<Intervalable> arrayList = new ArrayList();
        if (this.point < intervalable.getStart()) {
            addToOverlaps(intervalable, arrayList, findOverlappingRanges(this.right, intervalable));
            addToOverlaps(intervalable, arrayList, checkForOverlapsToTheRight(intervalable));
        } else if (this.point > intervalable.getEnd()) {
            addToOverlaps(intervalable, arrayList, findOverlappingRanges(this.left, intervalable));
            addToOverlaps(intervalable, arrayList, checkForOverlapsToTheLeft(intervalable));
        } else {
            addToOverlaps(intervalable, arrayList, this.intervals);
            addToOverlaps(intervalable, arrayList, findOverlappingRanges(this.left, intervalable));
            addToOverlaps(intervalable, arrayList, findOverlappingRanges(this.right, intervalable));
        }
        return arrayList;
    }

    protected void addToOverlaps(Intervalable intervalable, List<Intervalable> list, List<Intervalable> list2) {
        for (Intervalable intervalable2 : list2) {
            if (!intervalable2.equals(intervalable)) {
                list.add(intervalable2);
            }
        }
    }

    protected List<Intervalable> checkForOverlapsToTheLeft(Intervalable intervalable) {
        return checkForOverlaps(intervalable, Direction.LEFT);
    }

    protected List<Intervalable> checkForOverlapsToTheRight(Intervalable intervalable) {
        return checkForOverlaps(intervalable, Direction.RIGHT);
    }

    protected List<Intervalable> checkForOverlaps(Intervalable intervalable, Direction direction) {
        List<Intervalable> arrayList = new ArrayList();
        for (Intervalable intervalable2 : this.intervals) {
            int i = AnonymousClass1.$SwitchMap$com$slzhibo$library$utils$tinypinyin$ahocorasick$interval$IntervalNode$Direction[direction.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (intervalable2.getEnd() >= intervalable.getStart()) {
                        arrayList.add(intervalable2);
                    }
                }
            } else if (intervalable2.getStart() <= intervalable.getEnd()) {
                arrayList.add(intervalable2);
            }
        }
        return arrayList;
    }

    protected List<Intervalable> findOverlappingRanges(IntervalNode intervalNode, Intervalable intervalable) {
        if (intervalNode == null) {
            return Collections.emptyList();
        }
        return intervalNode.findOverlaps(intervalable);
    }
}
