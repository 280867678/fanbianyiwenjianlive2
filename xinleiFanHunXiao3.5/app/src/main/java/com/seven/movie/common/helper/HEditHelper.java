package com.seven.movie.common.helper;

import android.view.View;
import android.widget.ImageView;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.view.HEditListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class HEditHelper<T> implements HEditListView.IEditOperation {
    private List<HEditBean<T>> editBeanList;
    private IEditListener editListener;
    private boolean isEdit;
    public boolean isSelectAll;
    private IOnItemClick onItemClick;

    /* loaded from: classes10.dex */
    public interface IEditListener {
        void deleteAll(List<HEditBean> list);

        void refresh();
    }

    /* loaded from: classes10.dex */
    public interface IOnItemClick {
        void onItemClick();
    }

    public List<HEditBean<T>> convertData(List<T> list) {
        this.editBeanList = new ArrayList();
        if (list == null || list.size() == 0) {
            return this.editBeanList;
        }
        for (T t : list) {
            HEditBean<T> hEditBean = new HEditBean<>();
            hEditBean.setData(t);
            if (this.isSelectAll) {
                hEditBean.setSelect(true);
            } else {
                hEditBean.setSelect(false);
            }
            this.editBeanList.add(hEditBean);
        }
        return this.editBeanList;
    }

    public List<HEditBean<T>> addConvertData(List<T> list) {
        ArrayList arrayList = new ArrayList();
        if (!(list == null || list.size() == 0)) {
            for (T t : list) {
                HEditBean<T> hEditBean = new HEditBean<>();
                hEditBean.setData(t);
                if (this.isSelectAll) {
                    hEditBean.setSelect(true);
                } else {
                    hEditBean.setSelect(false);
                }
                arrayList.add(hEditBean);
                this.editBeanList.add(hEditBean);
            }
        }
        return arrayList;
    }

    public void removeEditData(int i) {
        if (this.editBeanList.size() - 1 <= i) {
            this.editBeanList.remove(i);
        }
    }

    public void addEditDataHead(HEditBean<T> hEditBean) {
        this.editBeanList.add(0, hEditBean);
    }

    public void setData(List<HEditBean<T>> list) {
        this.editBeanList = list;
    }

    public void bindItemClick() {
        IOnItemClick iOnItemClick = this.onItemClick;
        if (iOnItemClick != null) {
            iOnItemClick.onItemClick();
        }
    }

    public void bindItemView(View view, HEditBean hEditBean) {
        changeEditState(view, this.isEdit);
        changeSelectState(view, hEditBean.isSelect());
    }

    public void onEditOnClick(View view, HEditBean hEditBean) {
        hEditBean.setSelect(!hEditBean.isSelect());
        if (view != null) {
            changeSelectState(view, hEditBean.isSelect());
        }
        IOnItemClick iOnItemClick = this.onItemClick;
        if (iOnItemClick != null) {
            iOnItemClick.onItemClick();
        }
    }

    private void changeEditState(View view, boolean z) {
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    private void changeSelectState(View view, boolean z) {
        ImageView imageView = (ImageView) view;
        if (z) {
            imageView.setImageResource(C3954R.mipmap.common_tick_sel);
        } else {
            imageView.setImageResource(C3954R.mipmap.common_tick_nor_gray);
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
        List<HEditBean<T>> list = this.editBeanList;
        if (list != null) {
            for (HEditBean<T> hEditBean : list) {
                hEditBean.setSelect(false);
            }
            refresh();
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public void selectAll() {
        List<HEditBean<T>> list = this.editBeanList;
        if (!(list == null || list.size() == 0)) {
            for (HEditBean<T> hEditBean : this.editBeanList) {
                hEditBean.setSelect(true);
            }
            this.isSelectAll = true;
            refresh();
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public void cancelSelectAll() {
        List<HEditBean<T>> list = this.editBeanList;
        if (!(list == null || list.size() == 0)) {
            for (HEditBean<T> hEditBean : this.editBeanList) {
                hEditBean.setSelect(false);
            }
            this.isSelectAll = false;
            refresh();
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public void excDelete() {
        IEditListener iEditListener;
        this.isSelectAll = false;
        List<HEditBean<T>> list = this.editBeanList;
        if (!(list == null || list.size() == 0)) {
            ArrayList arrayList = new ArrayList();
            for (HEditBean<T> hEditBean : this.editBeanList) {
                if (hEditBean.isSelect()) {
                    arrayList.add(hEditBean);
                }
            }
            if (!(arrayList.size() == 0 || (iEditListener = this.editListener) == null)) {
                iEditListener.deleteAll(arrayList);
            }
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public void deleteSuccess() {
        List<HEditBean<T>> list = this.editBeanList;
        if (list != null && list.size() != 0) {
            Iterator<HEditBean<T>> it2 = this.editBeanList.iterator();
            while (it2.hasNext()) {
                if (it2.next().isSelect()) {
                    it2.remove();
                }
            }
            refresh();
        }
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public int selectCount() {
        List<HEditBean<T>> list = this.editBeanList;
        int i = 0;
        if (!(list == null || list.size() == 0)) {
            for (HEditBean<T> hEditBean : this.editBeanList) {
                if (hEditBean.isSelect()) {
                    i++;
                }
            }
        }
        return i;
    }

    @Override // com.seven.movie.common.view.HEditListView.IEditOperation
    public boolean isSelectAll() {
        List<HEditBean<T>> list = this.editBeanList;
        int size = (list == null || list.size() == 0) ? 0 : this.editBeanList.size();
        return size != 0 && size == selectCount();
    }

    public void refresh() {
        IEditListener iEditListener = this.editListener;
        if (iEditListener != null) {
            iEditListener.refresh();
        }
    }

    public void setEditListener(IEditListener iEditListener) {
        this.editListener = iEditListener;
    }

    public void setOnItemClick(IOnItemClick iOnItemClick) {
        this.onItemClick = iOnItemClick;
    }

    public boolean isEdit() {
        return this.isEdit;
    }
}
