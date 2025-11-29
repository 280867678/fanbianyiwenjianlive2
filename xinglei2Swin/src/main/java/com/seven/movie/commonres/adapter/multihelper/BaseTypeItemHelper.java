package com.seven.movie.commonres.adapter.multihelper;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\u0018\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0018\u001a\u00020\u0004J\u001e\u0010\u0019\u001a\u00020\u00142\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u0004J\u0018\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0004J\b\u0010\u001e\u001a\u00020\u0014H&J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\b\u0010 \u001a\u00020\u0014H\u0002J\u0010\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0001H\u0002J\b\u0010#\u001a\u00020\u0014H\u0002J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0006\u0010%\u001a\u00020\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/seven/movie/commonres/adapter/multihelper/BaseTypeItemHelper;", "", "()V", "currentType", "", "getCurrentType", "()I", "setCurrentType", "(I)V", "groupCount", "getGroupCount", "setGroupCount", "itemLinkedList", "Ljava/util/LinkedList;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "getItemLinkedList", "()Ljava/util/LinkedList;", "setItemLinkedList", "(Ljava/util/LinkedList;)V", "add2Full", "", "count", "addItem", "data", "type", "addList", "item", "", "calculateFull", "columnCount", "check2Full", "checkType", "clearData", "createItem", "itemData", "createNullItem", "getTypeItemLinkedList", "initLoader", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public abstract class BaseTypeItemHelper {
    private int currentType = -1;
    private int groupCount;
    @NotNull
    private LinkedList<MultiTypeItem> itemLinkedList = new LinkedList();

    public abstract void check2Full();

    protected final int getCurrentType() {
        return this.currentType;
    }

    protected final void setCurrentType(int i) {
        this.currentType = i;
    }

    protected final int getGroupCount() {
        return this.groupCount;
    }

    protected final void setGroupCount(int i) {
        this.groupCount = i;
    }

    @NotNull
    protected final LinkedList<MultiTypeItem> getItemLinkedList() {
        return this.itemLinkedList;
    }

    protected final void setItemLinkedList(@NotNull LinkedList<MultiTypeItem> linkedList) {
        Intrinsics.checkNotNullParameter(linkedList, "<set-?>");
        this.itemLinkedList = linkedList;
    }

    @NotNull
    public final LinkedList<MultiTypeItem> getTypeItemLinkedList() {
        Object clone = this.itemLinkedList.clone();
        if (clone != null) {
            return (LinkedList) clone;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.util.LinkedList<com.seven.movie.commonres.adapter.multihelper.MultiTypeItem>");
    }

    public final void addItem(@Nullable Object obj, int i) {
        if (obj != null) {
            checkType(i);
            createItem(obj);
        }
    }

    public final void addList(@Nullable List<? extends Object> list, int i) {
        Object obj;
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                if (obj == null) {
                    for (Object obj2 : list) {
                        checkType(i);
                        createItem(obj2);
                    }
                }
            }
        }
        obj2 = 1;
        if (obj2 == null) {
            for (Object obj22 : list) {
                checkType(i);
                createItem(obj22);
            }
        }
    }

    private final void createItem(Object obj) {
        this.itemLinkedList.add(new MultiTypeItem(this.currentType, obj, this.groupCount));
    }

    private final void checkType(int i) {
        int i2 = this.currentType;
        if (i2 == -1) {
            this.currentType = i;
            this.groupCount++;
        } else if (i2 == i) {
            this.groupCount++;
        } else {
            check2Full();
            this.currentType = i;
            this.groupCount = 1;
        }
    }

    protected final void calculateFull(int i, int i2) {
        i %= i2;
        if (i != 0) {
            add2Full(i2 - i);
        }
    }

    private final void add2Full(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            createNullItem();
        }
    }

    private final void createNullItem() {
        this.itemLinkedList.add(new MultiTypeItem(this.currentType, null, this.groupCount));
    }

    public final void initLoader() {
        this.groupCount = 0;
        this.currentType = -1;
        clearData();
    }

    private final void clearData() {
        Object obj;
        Collection collection = this.itemLinkedList;
        if (collection != null) {
            if (!collection.isEmpty()) {
                obj = null;
                if (obj != null) {
                    this.itemLinkedList.clear();
                }
            }
        }
        obj = 1;
        if (obj != null) {
            this.itemLinkedList.clear();
        }
    }
}
