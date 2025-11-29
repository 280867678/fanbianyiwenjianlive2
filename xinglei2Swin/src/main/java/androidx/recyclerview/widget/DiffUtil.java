package androidx.recyclerview.widget;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DiffUtil {
    private static final Comparator<Diagonal> DIAGONAL_COMPARATOR = new Comparator<Diagonal>() {
        public int compare(Diagonal diagonal, Diagonal diagonal2) {
            return diagonal.x - diagonal2.x;
        }
    };

    public static abstract class Callback {
        public abstract boolean areContentsTheSame(int i, int i2);

        public abstract boolean areItemsTheSame(int i, int i2);

        @Nullable
        public Object getChangePayload(int i, int i2) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    static class CenteredArray {
        private final int[] mData;
        private final int mMid = (this.mData.length / 2);

        CenteredArray(int i) {
            this.mData = new int[i];
        }

        int get(int i) {
            return this.mData[i + this.mMid];
        }

        int[] backingData() {
            return this.mData;
        }

        void set(int i, int i2) {
            this.mData[i + this.mMid] = i2;
        }

        public void fill(int i) {
            Arrays.fill(this.mData, i);
        }
    }

    static class Diagonal {
        public final int size;
        public final int x;
        public final int y;

        Diagonal(int i, int i2, int i3) {
            this.x = i;
            this.y = i2;
            this.size = i3;
        }

        int endX() {
            return this.x + this.size;
        }

        int endY() {
            return this.y + this.size;
        }
    }

    public static class DiffResult {
        private static final int FLAG_CHANGED = 2;
        private static final int FLAG_MASK = 15;
        private static final int FLAG_MOVED = 12;
        private static final int FLAG_MOVED_CHANGED = 4;
        private static final int FLAG_MOVED_NOT_CHANGED = 8;
        private static final int FLAG_NOT_CHANGED = 1;
        private static final int FLAG_OFFSET = 4;
        public static final int NO_POSITION = -1;
        private final Callback mCallback;
        private final boolean mDetectMoves;
        private final List<Diagonal> mDiagonals;
        private final int[] mNewItemStatuses;
        private final int mNewListSize;
        private final int[] mOldItemStatuses;
        private final int mOldListSize;

        DiffResult(Callback callback, List<Diagonal> list, int[] iArr, int[] iArr2, boolean z) {
            this.mDiagonals = list;
            this.mOldItemStatuses = iArr;
            this.mNewItemStatuses = iArr2;
            Arrays.fill(this.mOldItemStatuses, 0);
            Arrays.fill(this.mNewItemStatuses, 0);
            this.mCallback = callback;
            this.mOldListSize = callback.getOldListSize();
            this.mNewListSize = callback.getNewListSize();
            this.mDetectMoves = z;
            addEdgeDiagonals();
            findMatchingItems();
        }

        private void addEdgeDiagonals() {
            Diagonal diagonal = this.mDiagonals.isEmpty() ? null : (Diagonal) this.mDiagonals.get(0);
            if (!(diagonal != null && diagonal.x == 0 && diagonal.y == 0)) {
                this.mDiagonals.add(0, new Diagonal(0, 0, 0));
            }
            this.mDiagonals.add(new Diagonal(this.mOldListSize, this.mNewListSize, 0));
        }

        private void findMatchingItems() {
            for (Diagonal diagonal : this.mDiagonals) {
                for (int i = 0; i < diagonal.size; i++) {
                    int i2 = diagonal.x + i;
                    int i3 = diagonal.y + i;
                    int i4 = this.mCallback.areContentsTheSame(i2, i3) ? 1 : 2;
                    this.mOldItemStatuses[i2] = (i3 << 4) | i4;
                    this.mNewItemStatuses[i3] = (i2 << 4) | i4;
                }
            }
            if (this.mDetectMoves) {
                findMoveMatches();
            }
        }

        private void findMoveMatches() {
            int i = 0;
            for (Diagonal diagonal : this.mDiagonals) {
                for (i = 
/*
Method generation error in method: androidx.recyclerview.widget.DiffUtil.DiffResult.findMoveMatches():void
jadx.core.utils.exceptions.CodegenException: Error generate insn: PHI: (r1_1 'i' int) = (r1_0 'i' int), (r1_4 'i' int) binds: {(r1_4 'i' int)=B:10:0x0023, (r1_0 'i' int)=B:0:0x0000} in method: androidx.recyclerview.widget.DiffUtil.DiffResult.findMoveMatches():void
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:226)
	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:184)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:61)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:201)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:61)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:187)
	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:330)
	at jadx.core.codegen.ClassGen.addMethods(ClassGen.java:267)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:230)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.addInnerClasses(ClassGen.java:243)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:229)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:85)
	at jadx.core.codegen.CodeGen.visit(CodeGen.java:19)
	at jadx.core.ProcessClass.process(ProcessClass.java:40)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: jadx.core.utils.exceptions.CodegenException: PHI can be used only in fallback mode
	at jadx.core.codegen.InsnGen.fallbackOnlyInsn(InsnGen.java:530)
	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:514)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:220)
	... 23 more

*/

                private void findMatchingAddition(int i) {
                    int size = this.mDiagonals.size();
                    int i2 = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        Diagonal diagonal = (Diagonal) this.mDiagonals.get(i3);
                        while (i2 < diagonal.y) {
                            if (this.mNewItemStatuses[i2] == 0 && this.mCallback.areItemsTheSame(i, i2)) {
                                size = this.mCallback.areContentsTheSame(i, i2) ? 8 : 4;
                                this.mOldItemStatuses[i] = (i2 << 4) | size;
                                this.mNewItemStatuses[i2] = (i << 4) | size;
                                return;
                            }
                            i2++;
                        }
                        i2 = diagonal.endY();
                    }
                }

                public int convertOldPositionToNew(@IntRange(from = 0) int i) {
                    if (i < 0 || i >= this.mOldListSize) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Index out of bounds - passed position = ");
                        stringBuilder.append(i);
                        stringBuilder.append(", old list size = ");
                        stringBuilder.append(this.mOldListSize);
                        throw new IndexOutOfBoundsException(stringBuilder.toString());
                    }
                    i = this.mOldItemStatuses[i];
                    return (i & 15) == 0 ? -1 : i >> 4;
                }

                public int convertNewPositionToOld(@IntRange(from = 0) int i) {
                    if (i < 0 || i >= this.mNewListSize) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Index out of bounds - passed position = ");
                        stringBuilder.append(i);
                        stringBuilder.append(", new list size = ");
                        stringBuilder.append(this.mNewListSize);
                        throw new IndexOutOfBoundsException(stringBuilder.toString());
                    }
                    i = this.mNewItemStatuses[i];
                    return (i & 15) == 0 ? -1 : i >> 4;
                }

                public void dispatchUpdatesTo(@NonNull Adapter adapter) {
                    dispatchUpdatesTo(new AdapterListUpdateCallback(adapter));
                }

                public void dispatchUpdatesTo(@NonNull ListUpdateCallback listUpdateCallback) {
                    if (listUpdateCallback instanceof BatchingListUpdateCallback) {
                        listUpdateCallback = (BatchingListUpdateCallback) listUpdateCallback;
                    } else {
                        listUpdateCallback = new BatchingListUpdateCallback(listUpdateCallback);
                    }
                    int i = this.mOldListSize;
                    Collection arrayDeque = new ArrayDeque();
                    int i2 = this.mOldListSize;
                    int i3 = this.mNewListSize;
                    for (int size = this.mDiagonals.size() - 1; size >= 0; size--) {
                        Diagonal diagonal = (Diagonal) this.mDiagonals.get(size);
                        int endX = diagonal.endX();
                        int endY = diagonal.endY();
                        while (true) {
                            int i4 = 0;
                            if (i2 <= endX) {
                                break;
                            }
                            i2--;
                            int i5 = this.mOldItemStatuses[i2];
                            if ((i5 & 12) != 0) {
                                int i6 = i5 >> 4;
                                PostponedUpdate postponedUpdate = getPostponedUpdate(arrayDeque, i6, false);
                                if (postponedUpdate != null) {
                                    i4 = (i - postponedUpdate.currentPos) - 1;
                                    listUpdateCallback.onMoved(i2, i4);
                                    if ((i5 & 4) != 0) {
                                        listUpdateCallback.onChanged(i4, 1, this.mCallback.getChangePayload(i2, i6));
                                    }
                                } else {
                                    arrayDeque.add(new PostponedUpdate(i2, (i - i2) - 1, true));
                                }
                            } else {
                                listUpdateCallback.onRemoved(i2, 1);
                                i--;
                            }
                        }
                        while (i3 > endY) {
                            i3--;
                            endX = this.mNewItemStatuses[i3];
                            if ((endX & 12) != 0) {
                                i5 = endX >> 4;
                                PostponedUpdate postponedUpdate2 = getPostponedUpdate(arrayDeque, i5, true);
                                if (postponedUpdate2 == null) {
                                    arrayDeque.add(new PostponedUpdate(i3, i - i2, false));
                                } else {
                                    listUpdateCallback.onMoved((i - postponedUpdate2.currentPos) - 1, i2);
                                    if ((endX & 4) != 0) {
                                        listUpdateCallback.onChanged(i2, 1, this.mCallback.getChangePayload(i5, i3));
                                    }
                                }
                            } else {
                                listUpdateCallback.onInserted(i2, 1);
                                i++;
                            }
                        }
                        i2 = diagonal.x;
                        i3 = diagonal.y;
                        while (i4 < diagonal.size) {
                            if ((this.mOldItemStatuses[i2] & 15) == 2) {
                                listUpdateCallback.onChanged(i2, 1, this.mCallback.getChangePayload(i2, i3));
                            }
                            i2++;
                            i3++;
                            i4++;
                        }
                        i2 = diagonal.x;
                        i3 = diagonal.y;
                    }
                    listUpdateCallback.dispatchLastEvent();
                }

                @Nullable
                private static PostponedUpdate getPostponedUpdate(Collection<PostponedUpdate> collection, int i, boolean z) {
                    PostponedUpdate postponedUpdate;
                    collection = collection.iterator();
                    while (collection.hasNext()) {
                        postponedUpdate = (PostponedUpdate) collection.next();
                        if (postponedUpdate.posInOwnerList == i && postponedUpdate.removal == z) {
                            collection.remove();
                            break;
                        }
                    }
                    postponedUpdate = null;
                    while (collection.hasNext() != 0) {
                        PostponedUpdate postponedUpdate2 = (PostponedUpdate) collection.next();
                        if (z) {
                            postponedUpdate2.currentPos--;
                        } else {
                            postponedUpdate2.currentPos++;
                        }
                    }
                    return postponedUpdate;
                }
            }

            public static abstract class ItemCallback<T> {
                public abstract boolean areContentsTheSame(@NonNull T t, @NonNull T t2);

                public abstract boolean areItemsTheSame(@NonNull T t, @NonNull T t2);

                @Nullable
                public Object getChangePayload(@NonNull T t, @NonNull T t2) {
                    return null;
                }
            }

            private static class PostponedUpdate {
                int currentPos;
                int posInOwnerList;
                boolean removal;

                PostponedUpdate(int i, int i2, boolean z) {
                    this.posInOwnerList = i;
                    this.currentPos = i2;
                    this.removal = z;
                }
            }

            static class Range {
                int newListEnd;
                int newListStart;
                int oldListEnd;
                int oldListStart;

                public Range(int i, int i2, int i3, int i4) {
                    this.oldListStart = i;
                    this.oldListEnd = i2;
                    this.newListStart = i3;
                    this.newListEnd = i4;
                }

                int oldSize() {
                    return this.oldListEnd - this.oldListStart;
                }

                int newSize() {
                    return this.newListEnd - this.newListStart;
                }
            }

            static class Snake {
                public int endX;
                public int endY;
                public boolean reverse;
                public int startX;
                public int startY;

                Snake() {
                }

                boolean hasAdditionOrRemoval() {
                    return this.endY - this.startY != this.endX - this.startX;
                }

                boolean isAddition() {
                    return this.endY - this.startY > this.endX - this.startX;
                }

                int diagonalSize() {
                    return Math.min(this.endX - this.startX, this.endY - this.startY);
                }

                @NonNull
                Diagonal toDiagonal() {
                    if (!hasAdditionOrRemoval()) {
                        int i = this.startX;
                        return new Diagonal(i, this.startY, this.endX - i);
                    } else if (this.reverse) {
                        return new Diagonal(this.startX, this.startY, diagonalSize());
                    } else {
                        if (isAddition()) {
                            return new Diagonal(this.startX, this.startY + 1, diagonalSize());
                        }
                        return new Diagonal(this.startX + 1, this.startY, diagonalSize());
                    }
                }
            }

            private DiffUtil() {
            }

            @NonNull
            public static DiffResult calculateDiff(@NonNull Callback callback) {
                return calculateDiff(callback, true);
            }

            @NonNull
            public static DiffResult calculateDiff(@NonNull Callback callback, boolean z) {
                int oldListSize = callback.getOldListSize();
                int newListSize = callback.getNewListSize();
                List arrayList = new ArrayList();
                List arrayList2 = new ArrayList();
                arrayList2.add(new Range(0, oldListSize, 0, newListSize));
                oldListSize = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
                CenteredArray centeredArray = new CenteredArray(oldListSize);
                CenteredArray centeredArray2 = new CenteredArray(oldListSize);
                List arrayList3 = new ArrayList();
                while (!arrayList2.isEmpty()) {
                    Range range = (Range) arrayList2.remove(arrayList2.size() - 1);
                    Snake midPoint = midPoint(range, callback, centeredArray, centeredArray2);
                    if (midPoint != null) {
                        if (midPoint.diagonalSize() > 0) {
                            arrayList.add(midPoint.toDiagonal());
                        }
                        Range range2 = arrayList3.isEmpty() ? new Range() : (Range) arrayList3.remove(arrayList3.size() - 1);
                        range2.oldListStart = range.oldListStart;
                        range2.newListStart = range.newListStart;
                        range2.oldListEnd = midPoint.startX;
                        range2.newListEnd = midPoint.startY;
                        arrayList2.add(range2);
                        range.oldListEnd = range.oldListEnd;
                        range.newListEnd = range.newListEnd;
                        range.oldListStart = midPoint.endX;
                        range.newListStart = midPoint.endY;
                        arrayList2.add(range);
                    } else {
                        arrayList3.add(range);
                    }
                }
                Collections.sort(arrayList, DIAGONAL_COMPARATOR);
                return new DiffResult(callback, arrayList, centeredArray.backingData(), centeredArray2.backingData(), z);
            }

            @Nullable
            private static Snake midPoint(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2) {
                if (range.oldSize() >= 1) {
                    if (range.newSize() >= 1) {
                        int oldSize = ((range.oldSize() + range.newSize()) + 1) / 2;
                        centeredArray.set(1, range.oldListStart);
                        centeredArray2.set(1, range.oldListEnd);
                        for (int i = 0; i < oldSize; i++) {
                            Snake forward = forward(range, callback, centeredArray, centeredArray2, i);
                            if (forward != null) {
                                return forward;
                            }
                            forward = backward(range, callback, centeredArray, centeredArray2, i);
                            if (forward != null) {
                                return forward;
                            }
                        }
                    }
                }
                return null;
            }

            @Nullable
            private static Snake forward(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i) {
                Range range2 = range;
                CenteredArray centeredArray3 = centeredArray;
                int i2 = i;
                Object obj = 1;
                if (Math.abs(range.oldSize() - range.newSize()) % 2 != 1) {
                    obj = null;
                }
                int oldSize = range.oldSize() - range.newSize();
                int i3 = -i2;
                int i4 = i3;
                while (i4 <= i2) {
                    int i5;
                    int i6;
                    int i7;
                    int i8;
                    Callback callback2;
                    int i9;
                    Snake snake;
                    CenteredArray centeredArray4;
                    if (i4 != i3) {
                        if (i4 == i2 || centeredArray3.get(i4 + 1) <= centeredArray3.get(i4 - 1)) {
                            i5 = centeredArray3.get(i4 - 1);
                            i6 = i5;
                            i5++;
                            i7 = (range2.newListStart + (i5 - range2.oldListStart)) - i4;
                            if (i2 != 0) {
                                if (i5 != i6) {
                                    i8 = i7 - 1;
                                    while (i5 < range2.oldListEnd && i7 < range2.newListEnd) {
                                        if (!callback.areItemsTheSame(i5, i7)) {
                                            break;
                                        }
                                        i5++;
                                        i7++;
                                    }
                                    callback2 = callback;
                                    centeredArray3.set(i4, i5);
                                    if (obj != null) {
                                        i9 = oldSize - i4;
                                        if (i9 >= i3 + 1 && i9 <= i2 - 1) {
                                            if (centeredArray2.get(i9) > i5) {
                                                snake = new Snake();
                                                snake.startX = i6;
                                                snake.startY = i8;
                                                snake.endX = i5;
                                                snake.endY = i7;
                                                snake.reverse = false;
                                                return snake;
                                            }
                                            i4 += 2;
                                        }
                                    }
                                    centeredArray4 = centeredArray2;
                                    i4 += 2;
                                }
                            }
                            i8 = i7;
                            while (i5 < range2.oldListEnd) {
                                if (!callback.areItemsTheSame(i5, i7)) {
                                    break;
                                }
                                i5++;
                                i7++;
                            }
                            callback2 = callback;
                            centeredArray3.set(i4, i5);
                            if (obj != null) {
                                i9 = oldSize - i4;
                                if (centeredArray2.get(i9) > i5) {
                                    i4 += 2;
                                } else {
                                    snake = new Snake();
                                    snake.startX = i6;
                                    snake.startY = i8;
                                    snake.endX = i5;
                                    snake.endY = i7;
                                    snake.reverse = false;
                                    return snake;
                                }
                            }
                            centeredArray4 = centeredArray2;
                            i4 += 2;
                        }
                    }
                    i5 = centeredArray3.get(i4 + 1);
                    i6 = i5;
                    i7 = (range2.newListStart + (i5 - range2.oldListStart)) - i4;
                    if (i2 != 0) {
                        if (i5 != i6) {
                            i8 = i7 - 1;
                            while (i5 < range2.oldListEnd) {
                                if (!callback.areItemsTheSame(i5, i7)) {
                                    break;
                                }
                                i5++;
                                i7++;
                            }
                            callback2 = callback;
                            centeredArray3.set(i4, i5);
                            if (obj != null) {
                                i9 = oldSize - i4;
                                if (centeredArray2.get(i9) > i5) {
                                    snake = new Snake();
                                    snake.startX = i6;
                                    snake.startY = i8;
                                    snake.endX = i5;
                                    snake.endY = i7;
                                    snake.reverse = false;
                                    return snake;
                                }
                                i4 += 2;
                            }
                            centeredArray4 = centeredArray2;
                            i4 += 2;
                        }
                    }
                    i8 = i7;
                    while (i5 < range2.oldListEnd) {
                        if (!callback.areItemsTheSame(i5, i7)) {
                            break;
                        }
                        i5++;
                        i7++;
                    }
                    callback2 = callback;
                    centeredArray3.set(i4, i5);
                    if (obj != null) {
                        i9 = oldSize - i4;
                        if (centeredArray2.get(i9) > i5) {
                            i4 += 2;
                        } else {
                            snake = new Snake();
                            snake.startX = i6;
                            snake.startY = i8;
                            snake.endX = i5;
                            snake.endY = i7;
                            snake.reverse = false;
                            return snake;
                        }
                    }
                    centeredArray4 = centeredArray2;
                    i4 += 2;
                }
                return null;
            }

            @Nullable
            private static Snake backward(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i) {
                Range range2 = range;
                CenteredArray centeredArray3 = centeredArray2;
                int i2 = i;
                Object obj = (range.oldSize() - range.newSize()) % 2 == 0 ? 1 : null;
                int oldSize = range.oldSize() - range.newSize();
                int i3 = -i2;
                int i4 = i3;
                while (i4 <= i2) {
                    int i5;
                    int i6;
                    int i7;
                    int i8;
                    Callback callback2;
                    int i9;
                    Snake snake;
                    CenteredArray centeredArray4;
                    if (i4 != i3) {
                        if (i4 == i2 || centeredArray3.get(i4 + 1) >= centeredArray3.get(i4 - 1)) {
                            i5 = centeredArray3.get(i4 - 1);
                            i6 = i5;
                            i5--;
                            i7 = range2.newListEnd - ((range2.oldListEnd - i5) - i4);
                            if (i2 != 0) {
                                if (i5 != i6) {
                                    i8 = i7 + 1;
                                    while (i5 > range2.oldListStart && i7 > range2.newListStart) {
                                        if (!callback.areItemsTheSame(i5 - 1, i7 - 1)) {
                                            break;
                                        }
                                        i5--;
                                        i7--;
                                    }
                                    callback2 = callback;
                                    centeredArray3.set(i4, i5);
                                    if (obj != null) {
                                        i9 = oldSize - i4;
                                        if (i9 >= i3 && i9 <= i2) {
                                            if (centeredArray.get(i9) < i5) {
                                                snake = new Snake();
                                                snake.startX = i5;
                                                snake.startY = i7;
                                                snake.endX = i6;
                                                snake.endY = i8;
                                                snake.reverse = true;
                                                return snake;
                                            }
                                            i4 += 2;
                                        }
                                    }
                                    centeredArray4 = centeredArray;
                                    i4 += 2;
                                }
                            }
                            i8 = i7;
                            while (i5 > range2.oldListStart) {
                                if (!callback.areItemsTheSame(i5 - 1, i7 - 1)) {
                                    break;
                                }
                                i5--;
                                i7--;
                            }
                            callback2 = callback;
                            centeredArray3.set(i4, i5);
                            if (obj != null) {
                                i9 = oldSize - i4;
                                if (centeredArray.get(i9) < i5) {
                                    i4 += 2;
                                } else {
                                    snake = new Snake();
                                    snake.startX = i5;
                                    snake.startY = i7;
                                    snake.endX = i6;
                                    snake.endY = i8;
                                    snake.reverse = true;
                                    return snake;
                                }
                            }
                            centeredArray4 = centeredArray;
                            i4 += 2;
                        }
                    }
                    i5 = centeredArray3.get(i4 + 1);
                    i6 = i5;
                    i7 = range2.newListEnd - ((range2.oldListEnd - i5) - i4);
                    if (i2 != 0) {
                        if (i5 != i6) {
                            i8 = i7 + 1;
                            while (i5 > range2.oldListStart) {
                                if (!callback.areItemsTheSame(i5 - 1, i7 - 1)) {
                                    break;
                                }
                                i5--;
                                i7--;
                            }
                            callback2 = callback;
                            centeredArray3.set(i4, i5);
                            if (obj != null) {
                                i9 = oldSize - i4;
                                if (centeredArray.get(i9) < i5) {
                                    snake = new Snake();
                                    snake.startX = i5;
                                    snake.startY = i7;
                                    snake.endX = i6;
                                    snake.endY = i8;
                                    snake.reverse = true;
                                    return snake;
                                }
                                i4 += 2;
                            }
                            centeredArray4 = centeredArray;
                            i4 += 2;
                        }
                    }
                    i8 = i7;
                    while (i5 > range2.oldListStart) {
                        if (!callback.areItemsTheSame(i5 - 1, i7 - 1)) {
                            break;
                        }
                        i5--;
                        i7--;
                    }
                    callback2 = callback;
                    centeredArray3.set(i4, i5);
                    if (obj != null) {
                        i9 = oldSize - i4;
                        if (centeredArray.get(i9) < i5) {
                            i4 += 2;
                        } else {
                            snake = new Snake();
                            snake.startX = i5;
                            snake.startY = i7;
                            snake.endX = i6;
                            snake.endY = i8;
                            snake.reverse = true;
                            return snake;
                        }
                    }
                    centeredArray4 = centeredArray;
                    i4 += 2;
                }
                return null;
            }
        }
