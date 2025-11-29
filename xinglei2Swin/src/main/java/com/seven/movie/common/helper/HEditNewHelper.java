package com.seven.movie.common.helper;

import android.view.View;
import android.widget.ImageView;
import com.seven.movie.common.R;
import com.seven.movie.common.mvp.model.entity.HEditNewBean;
import com.seven.movie.common.view.HEditListView.IEditOperation;
import com.seven.movie.commonservice.community.listener.EditListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002./B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0012J\u0016\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\u0018\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002J\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eJ\b\u0010 \u001a\u00020\u0012H\u0016J\b\u0010!\u001a\u00020\u0012H\u0016J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\"\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020\u0012J\u000e\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&J\b\u0010'\u001a\u00020\u0012H\u0016J\b\u0010(\u001a\u00020&H\u0016J\u0016\u0010)\u001a\u00020\u00122\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004J\u0010\u0010+\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010,\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\b\u0010-\u001a\u00020\u0012H\u0016R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/seven/movie/common/helper/HEditNewHelper;", "Lcom/seven/movie/common/view/HEditListView$IEditOperation;", "()V", "editBeanList", "", "Lcom/seven/movie/common/mvp/model/entity/HEditNewBean;", "editListener", "Lcom/seven/movie/common/helper/HEditNewHelper$IEditListener;", "isEdit", "", "isSelectAll", "onItemClick", "Lcom/seven/movie/common/helper/HEditNewHelper$IOnItemClick;", "addConvertData", "", "originDatas", "Lcom/seven/movie/commonservice/community/listener/EditListener;", "addEditDataHead", "", "editBean", "bindItemClick", "bindItemView", "editView", "Landroid/view/View;", "hEditBean", "cancelEdit", "cancelSelectAll", "changeEditState", "changeSelectState", "isSelect", "isEnable", "convertData", "deleteSuccess", "excDelete", "onEditOnClick", "refresh", "removeEditData", "position", "", "selectAll", "selectCount", "setData", "list", "setEditListener", "setOnItemClick", "showEdit", "IEditListener", "IOnItemClick", "Common_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HEditNewHelper implements IEditOperation {
    private List<HEditNewBean> editBeanList;
    private HEditNewHelper$IEditListener editListener;
    private boolean isEdit;
    private boolean isSelectAll;
    private HEditNewHelper$IOnItemClick onItemClick;

    @Nullable
    public final List<HEditNewBean> convertData(@Nullable List<? extends EditListener> list) {
        this.editBeanList = new ArrayList();
        if (list != null) {
            if (list.size() != 0) {
                for (EditListener editListener : list) {
                    HEditNewBean hEditNewBean = new HEditNewBean();
                    hEditNewBean.setData(editListener);
                    if (this.isSelectAll) {
                        hEditNewBean.setSelect(editListener.isEnable());
                    } else {
                        hEditNewBean.setSelect(false);
                    }
                    List list2 = this.editBeanList;
                    if (list2 != null) {
                        list2.add(hEditNewBean);
                    }
                }
                return this.editBeanList;
            }
        }
        return this.editBeanList;
    }

    @Nullable
    public final List<HEditNewBean> addConvertData(@Nullable List<? extends EditListener> list) {
        List<HEditNewBean> arrayList = new ArrayList();
        if (list != null) {
            if (list.size() != 0) {
                for (EditListener editListener : list) {
                    HEditNewBean hEditNewBean = new HEditNewBean();
                    hEditNewBean.setData(editListener);
                    if (this.isSelectAll) {
                        hEditNewBean.setSelect(editListener.isEnable());
                    } else {
                        hEditNewBean.setSelect(false);
                    }
                    arrayList.add(hEditNewBean);
                    List list2 = this.editBeanList;
                    Intrinsics.checkNotNull(list2);
                    list2.add(hEditNewBean);
                }
            }
        }
        return arrayList;
    }

    public final void removeEditData(int i) {
        List list = this.editBeanList;
        Intrinsics.checkNotNull(list);
        if (list.size() - 1 <= i) {
            list = this.editBeanList;
            Intrinsics.checkNotNull(list);
            list.remove(i);
        }
    }

    public final void addEditDataHead(@NotNull HEditNewBean hEditNewBean) {
        Intrinsics.checkNotNullParameter(hEditNewBean, "editBean");
        List list = this.editBeanList;
        Intrinsics.checkNotNull(list);
        list.add(0, hEditNewBean);
    }

    public final void setData(@Nullable List<HEditNewBean> list) {
        this.editBeanList = list;
    }

    public final void bindItemClick() {
        HEditNewHelper$IOnItemClick hEditNewHelper$IOnItemClick = this.onItemClick;
        if (hEditNewHelper$IOnItemClick != null) {
            hEditNewHelper$IOnItemClick.onItemClick();
        }
    }

    public final void bindItemView(@NotNull View view, @NotNull HEditNewBean hEditNewBean) {
        Intrinsics.checkNotNullParameter(view, "editView");
        Intrinsics.checkNotNullParameter(hEditNewBean, "hEditBean");
        changeEditState(view, this.isEdit);
        changeSelectState(view, hEditNewBean.isSelect(), hEditNewBean.isEnable());
    }

    public final void onEditOnClick(@Nullable View view, @NotNull HEditNewBean hEditNewBean) {
        Intrinsics.checkNotNullParameter(hEditNewBean, "hEditBean");
        if (hEditNewBean.isEnable()) {
            hEditNewBean.setSelect(hEditNewBean.isSelect() ^ 1);
            if (view != null) {
                changeSelectState(view, hEditNewBean.isSelect(), hEditNewBean.isEnable());
            }
            view = this.onItemClick;
            if (view != null) {
                view.onItemClick();
            }
        }
    }

    private final void changeEditState(View view, boolean z) {
        if (z) {
            view.setVisibility(false);
        } else {
            view.setVisibility(true);
        }
    }

    private final void changeSelectState(View view, boolean z, boolean z2) {
        if (view != null) {
            ImageView imageView = (ImageView) view;
            if (z && z2) {
                imageView.setImageResource(R.mipmap.common_tick_sel);
                return;
            } else if (z2) {
                imageView.setImageResource(R.mipmap.common_tick_nor_gray);
                return;
            } else {
                imageView.setImageResource(R.mipmap.common_tick_dis);
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
    }

    public void showEdit() {
        this.isEdit = true;
        if (this.editBeanList != null) {
            refresh();
        }
    }

    public void cancelEdit() {
        this.isEdit = false;
        List<HEditNewBean> list = this.editBeanList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            for (HEditNewBean select : list) {
                select.setSelect(false);
            }
            refresh();
        }
    }

    public void selectAll() {
        List list = this.editBeanList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                List<HEditNewBean> list2 = this.editBeanList;
                Intrinsics.checkNotNull(list2);
                for (HEditNewBean select : list2) {
                    select.setSelect(true);
                }
                this.isSelectAll = true;
                refresh();
            }
        }
    }

    public void cancelSelectAll() {
        List list = this.editBeanList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                List<HEditNewBean> list2 = this.editBeanList;
                Intrinsics.checkNotNull(list2);
                for (HEditNewBean select : list2) {
                    select.setSelect(false);
                }
                this.isSelectAll = false;
                refresh();
            }
        }
    }

    public void excDelete() {
        this.isSelectAll = false;
        List list = this.editBeanList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                list = new ArrayList();
                List<HEditNewBean> list2 = this.editBeanList;
                Intrinsics.checkNotNull(list2);
                for (HEditNewBean hEditNewBean : list2) {
                    if (hEditNewBean.isSelect()) {
                        list.add(hEditNewBean);
                    }
                }
                if (list.size() != 0) {
                    HEditNewHelper$IEditListener hEditNewHelper$IEditListener = this.editListener;
                    if (hEditNewHelper$IEditListener != null) {
                        Intrinsics.checkNotNull(hEditNewHelper$IEditListener);
                        hEditNewHelper$IEditListener.deleteAll(list);
                    }
                }
            }
        }
    }

    public void deleteSuccess() {
        List list = this.editBeanList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                list = this.editBeanList;
                Intrinsics.checkNotNull(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((HEditNewBean) it.next()).isSelect()) {
                        it.remove();
                    }
                }
                refresh();
            }
        }
    }

    public int selectCount() {
        List list = this.editBeanList;
        int i = 0;
        if (list != null) {
            if (list == null || list.size() != 0) {
                List<HEditNewBean> list2 = this.editBeanList;
                Intrinsics.checkNotNull(list2);
                for (HEditNewBean hEditNewBean : list2) {
                    if (hEditNewBean.isSelect() && hEditNewBean.isEnable()) {
                        i++;
                    }
                }
            }
        }
        return i;
    }

    public boolean isSelectAll() {
        int i;
        List list = this.editBeanList;
        boolean z = false;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                Iterable<HEditNewBean> iterable = this.editBeanList;
                if (iterable != null) {
                    i = 0;
                    for (HEditNewBean isEnable : iterable) {
                        if (isEnable.isEnable()) {
                            i++;
                        }
                    }
                    if (i == 0) {
                        return false;
                    }
                    if (i == selectCount()) {
                        z = true;
                    }
                    return z;
                }
            }
        }
        i = 0;
        if (i == 0) {
            return false;
        }
        if (i == selectCount()) {
            z = true;
        }
        return z;
    }

    public final void refresh() {
        HEditNewHelper$IEditListener hEditNewHelper$IEditListener = this.editListener;
        if (hEditNewHelper$IEditListener != null) {
            Intrinsics.checkNotNull(hEditNewHelper$IEditListener);
            hEditNewHelper$IEditListener.refresh();
        }
    }

    public final void setEditListener(@Nullable HEditNewHelper$IEditListener hEditNewHelper$IEditListener) {
        this.editListener = hEditNewHelper$IEditListener;
    }

    public final void setOnItemClick(@Nullable HEditNewHelper$IOnItemClick hEditNewHelper$IOnItemClick) {
        this.onItemClick = hEditNewHelper$IOnItemClick;
    }

    public final boolean isEdit() {
        return this.isEdit;
    }
}
