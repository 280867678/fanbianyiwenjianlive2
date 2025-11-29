package com.seven.movie.common.helper;

import android.view.View;
import android.widget.ImageView;
import com.alipay.sdk.widget.C1065j;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.mvp.model.entity.HEditNewBean;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonservice.community.listener.EditListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002./B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0012J\u0016\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\u0018\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002J\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eJ\b\u0010 \u001a\u00020\u0012H\u0016J\b\u0010!\u001a\u00020\u0012H\u0016J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\"\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020\u0012J\u000e\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&J\b\u0010'\u001a\u00020\u0012H\u0016J\b\u0010(\u001a\u00020&H\u0016J\u0016\u0010)\u001a\u00020\u00122\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004J\u0010\u0010+\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010,\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\b\u0010-\u001a\u00020\u0012H\u0016R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, m104d2 = {"Lcom/seven/movie/common/helper/HEditNewHelper;", "Lcom/seven/movie/common/view/HEditListView$IEditOperation;", "()V", "editBeanList", "", "Lcom/seven/movie/common/mvp/model/entity/HEditNewBean;", "editListener", "Lcom/seven/movie/common/helper/HEditNewHelper$IEditListener;", "isEdit", "", "isSelectAll", "onItemClick", "Lcom/seven/movie/common/helper/HEditNewHelper$IOnItemClick;", "addConvertData", "", "originDatas", "Lcom/seven/movie/commonservice/community/listener/EditListener;", "addEditDataHead", "", "editBean", "bindItemClick", "bindItemView", "editView", "Landroid/view/View;", "hEditBean", "cancelEdit", "cancelSelectAll", "changeEditState", "changeSelectState", "isSelect", "isEnable", "convertData", "deleteSuccess", "excDelete", "onEditOnClick", C1065j.f703l, "removeEditData", "position", "", "selectAll", "selectCount", "setData", "list", "setEditListener", "setOnItemClick", "showEdit", "IEditListener", "IOnItemClick", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class HEditNewHelper implements HEditListView.IEditOperation {
    private List<HEditNewBean> editBeanList;
    private IEditListener editListener;
    private boolean isEdit;
    private boolean isSelectAll;
    private IOnItemClick onItemClick;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/common/helper/HEditNewHelper$IEditListener;", "", "deleteAll", "", "list", "", "Lcom/seven/movie/common/mvp/model/entity/HEditNewBean;", C1065j.f703l, "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public interface IEditListener {
        void deleteAll(@Nullable List<HEditNewBean> list);

        void refresh();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/common/helper/HEditNewHelper$IOnItemClick;", "", "onItemClick", "", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public interface IOnItemClick {
        void onItemClick();
    }

    @Nullable
    public final List<HEditNewBean> convertData(@Nullable List<? extends EditListener> list) {
        this.editBeanList = new ArrayList();
        if (list == null || list.size() == 0) {
            return this.editBeanList;
        }
        for (EditListener editListener : list) {
            HEditNewBean hEditNewBean = new HEditNewBean();
            hEditNewBean.setData(editListener);
            if (this.isSelectAll) {
                hEditNewBean.setSelect(editListener.isEnable());
            } else {
                hEditNewBean.setSelect(false);
            }
            List<HEditNewBean> list2 = this.editBeanList;
            if (list2 != null) {
                list2.add(hEditNewBean);
            }
        }
        return this.editBeanList;
    }

    @Nullable
    public final List<HEditNewBean> addConvertData(@Nullable List<? extends EditListener> list) {
        ArrayList arrayList = new ArrayList();
        if (!(list == null || list.size() == 0)) {
            for (EditListener editListener : list) {
                HEditNewBean hEditNewBean = new HEditNewBean();
                hEditNewBean.setData(editListener);
                if (this.isSelectAll) {
                    hEditNewBean.setSelect(editListener.isEnable());
                } else {
                    hEditNewBean.setSelect(false);
                }
                arrayList.add(hEditNewBean);
                List<HEditNewBean> list2 = this.editBeanList;
                Intrinsics.checkNotNull(list2);
                list2.add(hEditNewBean);
            }
        }
        return arrayList;
    }

    public final void removeEditData(int i) {
        List<HEditNewBean> list = this.editBeanList;
        Intrinsics.checkNotNull(list);
        if (list.size() - 1 <= i) {
            List<HEditNewBean> list2 = this.editBeanList;
            Intrinsics.checkNotNull(list2);
            list2.remove(i);
        }
    }

    public final void addEditDataHead(@NotNull HEditNewBean editBean) {
        Intrinsics.checkNotNullParameter(editBean, "editBean");
        List<HEditNewBean> list = this.editBeanList;
        Intrinsics.checkNotNull(list);
        list.add(0, editBean);
    }

    public final void setData(@Nullable List<HEditNewBean> list) {
        this.editBeanList = list;
    }

    public final void bindItemClick() {
        IOnItemClick iOnItemClick = this.onItemClick;
        if (iOnItemClick != null) {
            iOnItemClick.onItemClick();
        }
    }

    public final void bindItemView(@NotNull View editView, @NotNull HEditNewBean hEditBean) {
        Intrinsics.checkNotNullParameter(editView, "editView");
        Intrinsics.checkNotNullParameter(hEditBean, "hEditBean");
        changeEditState(editView, this.isEdit);
        changeSelectState(editView, hEditBean.isSelect(), hEditBean.isEnable());
    }

    public final void onEditOnClick(@Nullable View view, @NotNull HEditNewBean hEditBean) {
        Intrinsics.checkNotNullParameter(hEditBean, "hEditBean");
        if (hEditBean.isEnable()) {
            hEditBean.setSelect(!hEditBean.isSelect());
            if (view != null) {
                changeSelectState(view, hEditBean.isSelect(), hEditBean.isEnable());
            }
            IOnItemClick iOnItemClick = this.onItemClick;
            if (iOnItemClick != null) {
                iOnItemClick.onItemClick();
            }
        }
    }

    private final void changeEditState(View view, boolean z) {
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    private final void changeSelectState(View view, boolean z, boolean z2) {
        if (view != null) {
            ImageView imageView = (ImageView) view;
            if (z && z2) {
                imageView.setImageResource(C3954R.mipmap.common_tick_sel);
            } else if (!z2) {
                imageView.setImageResource(C3954R.mipmap.common_tick_dis);
            } else {
                imageView.setImageResource(C3954R.mipmap.common_tick_nor_gray);
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public void showEdit() {
        this.isEdit = true;
        if (this.editBeanList != null) {
            refresh();
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public void cancelEdit() {
        this.isEdit = false;
        List<HEditNewBean> list = this.editBeanList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            for (HEditNewBean hEditNewBean : list) {
                hEditNewBean.setSelect(false);
            }
            refresh();
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public void selectAll() {
        List<HEditNewBean> list = this.editBeanList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                List<HEditNewBean> list2 = this.editBeanList;
                Intrinsics.checkNotNull(list2);
                for (HEditNewBean hEditNewBean : list2) {
                    hEditNewBean.setSelect(true);
                }
                this.isSelectAll = true;
                refresh();
            }
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public void cancelSelectAll() {
        List<HEditNewBean> list = this.editBeanList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                List<HEditNewBean> list2 = this.editBeanList;
                Intrinsics.checkNotNull(list2);
                for (HEditNewBean hEditNewBean : list2) {
                    hEditNewBean.setSelect(false);
                }
                this.isSelectAll = false;
                refresh();
            }
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public void excDelete() {
        IEditListener iEditListener;
        this.isSelectAll = false;
        List<HEditNewBean> list = this.editBeanList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                ArrayList arrayList = new ArrayList();
                List<HEditNewBean> list2 = this.editBeanList;
                Intrinsics.checkNotNull(list2);
                for (HEditNewBean hEditNewBean : list2) {
                    if (hEditNewBean.isSelect()) {
                        arrayList.add(hEditNewBean);
                    }
                }
                if (!(arrayList.size() == 0 || (iEditListener = this.editListener) == null)) {
                    Intrinsics.checkNotNull(iEditListener);
                    iEditListener.deleteAll(arrayList);
                }
            }
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public void deleteSuccess() {
        List<HEditNewBean> list = this.editBeanList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                List<HEditNewBean> list2 = this.editBeanList;
                Intrinsics.checkNotNull(list2);
                Iterator<HEditNewBean> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (it2.next().isSelect()) {
                        it2.remove();
                    }
                }
                refresh();
            }
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public int selectCount() {
        List<HEditNewBean> list = this.editBeanList;
        int i = 0;
        if (list != null && (list == null || list.size() != 0)) {
            List<HEditNewBean> list2 = this.editBeanList;
            Intrinsics.checkNotNull(list2);
            for (HEditNewBean hEditNewBean : list2) {
                if (hEditNewBean.isSelect() && hEditNewBean.isEnable()) {
                    i++;
                }
            }
        }
        return i;
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public boolean isSelectAll() {
        int i;
        List<HEditNewBean> list;
        List<HEditNewBean> list2 = this.editBeanList;
        if (list2 != null) {
            Intrinsics.checkNotNull(list2);
            if (!(list2.size() == 0 || (list = this.editBeanList) == null)) {
                i = 0;
                for (HEditNewBean hEditNewBean : list) {
                    if (hEditNewBean.isEnable()) {
                        i++;
                    }
                }
                return i == 0 && i == selectCount();
            }
        }
        i = 0;
        if (i == 0) {
            return false;
        }
    }

    public final void refresh() {
        IEditListener iEditListener = this.editListener;
        if (iEditListener != null) {
            Intrinsics.checkNotNull(iEditListener);
            iEditListener.refresh();
        }
    }

    public final void setEditListener(@Nullable IEditListener iEditListener) {
        this.editListener = iEditListener;
    }

    public final void setOnItemClick(@Nullable IOnItemClick iOnItemClick) {
        this.onItemClick = iOnItemClick;
    }

    public final boolean isEdit() {
        return this.isEdit;
    }
}
