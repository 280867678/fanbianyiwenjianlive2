package com.seven.movie.common.mvp.model.adapter;

import com.common.use.util.ArrayUtils;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u0004J\u001e\u0010\u0013\u001a\u00020\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u0004J\u0006\u0010\u0016\u001a\u00020\u0010J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u0006\u0010\u0018\u001a\u00020\u0010J\u0012\u0010\u0019\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0002J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0006\u0010\u001b\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m104d2 = {"Lcom/seven/movie/common/mvp/model/adapter/MultiSearchHelper;", "", "()V", "currentType", "", "getCurrentType", "()I", "setCurrentType", "(I)V", "groupCount", "getGroupCount", "setGroupCount", "multiTypeItemLinkedList", "Ljava/util/LinkedList;", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "addItem", "", "data", "itemType", "addList", "itemData", "", "addTitle", "checkType", "clearData", "createMultiItem", "getMultiTypeItemLinkedList", "initLoader", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class MultiSearchHelper {
    private int groupCount;
    private int currentType = -1;
    private LinkedList<MultiSearchItem> multiTypeItemLinkedList = new LinkedList<>();

    public final int getGroupCount() {
        return this.groupCount;
    }

    public final void setGroupCount(int i) {
        this.groupCount = i;
    }

    public final int getCurrentType() {
        return this.currentType;
    }

    public final void setCurrentType(int i) {
        this.currentType = i;
    }

    @NotNull
    public final LinkedList<MultiSearchItem> getMultiTypeItemLinkedList() {
        Object clone = this.multiTypeItemLinkedList.clone();
        if (clone != null) {
            return (LinkedList) clone;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.util.LinkedList<com.seven.movie.common.mvp.model.adapter.MultiSearchItem>");
    }

    private final void checkType(int i) {
        if (this.currentType == -1) {
            this.currentType = i;
        }
        if (this.currentType == i) {
            this.groupCount++;
            return;
        }
        this.currentType = i;
        this.groupCount = 1;
    }

    public final void addTitle() {
        checkType(0);
        createMultiItem(null);
    }

    public final void addItem(@Nullable Object obj, int i) {
        if (obj != null) {
            checkType(i);
            createMultiItem(obj);
        }
    }

    public final void initLoader() {
        this.groupCount = 0;
        this.currentType = -1;
        clearData();
    }

    public final void clearData() {
        if (!ArrayUtils.isEmpty(this.multiTypeItemLinkedList)) {
            this.multiTypeItemLinkedList.clear();
        }
    }

    private final void createMultiItem(Object obj) {
        this.multiTypeItemLinkedList.add(new MultiSearchItem(this.currentType, obj, this.groupCount));
    }

    public final void addList(@Nullable List<? extends Object> list, int i) {
        if (list != null) {
            for (Object obj : list) {
                checkType(i);
                createMultiItem(obj);
            }
        }
    }
}
