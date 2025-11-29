package com.seven.movie.common.helper;

import android.view.View;
import android.widget.ImageView;
import com.seven.movie.common.R;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.view.HEditListView.IEditOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class HEditHelper<T> implements IEditOperation {
    private List<HEditBean<T>> editBeanList;
    private HEditHelper$IEditListener editListener;
    private boolean isEdit;
    public boolean isSelectAll;
    private HEditHelper$IOnItemClick onItemClick;

    public List<HEditBean<T>> convertData(List<T> list) {
        this.editBeanList = new ArrayList();
        if (list != null) {
            if (list.size() != 0) {
                for (Object next : list) {
                    HEditBean hEditBean = new HEditBean();
                    hEditBean.setData(next);
                    if (this.isSelectAll) {
                        hEditBean.setSelect(true);
                    } else {
                        hEditBean.setSelect(false);
                    }
                    this.editBeanList.add(hEditBean);
                }
                return this.editBeanList;
            }
        }
        return this.editBeanList;
    }

    public List<HEditBean<T>> addConvertData(List<T> list) {
        List<HEditBean<T>> arrayList = new ArrayList();
        if (list != null) {
            if (list.size() != 0) {
                for (Object next : list) {
                    HEditBean hEditBean = new HEditBean();
                    hEditBean.setData(next);
                    if (this.isSelectAll) {
                        hEditBean.setSelect(true);
                    } else {
                        hEditBean.setSelect(false);
                    }
                    arrayList.add(hEditBean);
                    this.editBeanList.add(hEditBean);
                }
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
        HEditHelper$IOnItemClick hEditHelper$IOnItemClick = this.onItemClick;
        if (hEditHelper$IOnItemClick != null) {
            hEditHelper$IOnItemClick.onItemClick();
        }
    }

    public void bindItemView(View view, HEditBean hEditBean) {
        changeEditState(view, this.isEdit);
        changeSelectState(view, hEditBean.isSelect());
    }

    public void onEditOnClick(View view, HEditBean hEditBean) {
        hEditBean.setSelect(hEditBean.isSelect() ^ 1);
        if (view != null) {
            changeSelectState(view, hEditBean.isSelect());
        }
        view = this.onItemClick;
        if (view != null) {
            view.onItemClick();
        }
    }

    private void changeEditState(View view, boolean z) {
        if (z) {
            view.setVisibility(false);
        } else {
            view.setVisibility(true);
        }
    }

    private void changeSelectState(View view, boolean z) {
        ImageView imageView = (ImageView) view;
        if (z) {
            imageView.setImageResource(R.mipmap.common_tick_sel);
        } else {
            imageView.setImageResource(R.mipmap.common_tick_nor_gray);
        }
    }

    public void showEdit() {
        this.isEdit = true;
        if (this.editBeanList != null) {
            refresh();
        }
    }

    public void cancelEdit() {
        this.isEdit = false;
        List<HEditBean> list = this.editBeanList;
        if (list != null) {
            for (HEditBean select : list) {
                select.setSelect(false);
            }
            refresh();
        }
    }

    public void selectAll() {
        List list = this.editBeanList;
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            for (HEditBean select : this.editBeanList) {
                select.setSelect(true);
            }
            this.isSelectAll = true;
            refresh();
        }
    }

    public void cancelSelectAll() {
        List list = this.editBeanList;
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            for (HEditBean select : this.editBeanList) {
                select.setSelect(false);
            }
            this.isSelectAll = false;
            refresh();
        }
    }

    public void excDelete() {
        this.isSelectAll = false;
        List list = this.editBeanList;
        if (list != null) {
            if (list.size() != 0) {
                list = new ArrayList();
                for (HEditBean hEditBean : this.editBeanList) {
                    if (hEditBean.isSelect()) {
                        list.add(hEditBean);
                    }
                }
                if (list.size() != 0) {
                    HEditHelper$IEditListener hEditHelper$IEditListener = this.editListener;
                    if (hEditHelper$IEditListener != null) {
                        hEditHelper$IEditListener.deleteAll(list);
                    }
                }
            }
        }
    }

    public void deleteSuccess() {
        List list = this.editBeanList;
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            Iterator it = this.editBeanList.iterator();
            while (it.hasNext()) {
                if (((HEditBean) it.next()).isSelect()) {
                    it.remove();
                }
            }
            refresh();
        }
    }

    public int selectCount() {
        List list = this.editBeanList;
        int i = 0;
        if (list != null) {
            if (list.size() != 0) {
                for (HEditBean isSelect : this.editBeanList) {
                    if (isSelect.isSelect()) {
                        i++;
                    }
                }
            }
        }
        return i;
    }

    public boolean isSelectAll() {
        int size;
        List list = this.editBeanList;
        boolean z = false;
        if (list != null) {
            if (list.size() != 0) {
                size = this.editBeanList.size();
                if (size == 0) {
                    return false;
                }
                if (size == selectCount()) {
                    z = true;
                }
                return z;
            }
        }
        size = 0;
        if (size == 0) {
            return false;
        }
        if (size == selectCount()) {
            z = true;
        }
        return z;
    }

    public void refresh() {
        HEditHelper$IEditListener hEditHelper$IEditListener = this.editListener;
        if (hEditHelper$IEditListener != null) {
            hEditHelper$IEditListener.refresh();
        }
    }

    public void setEditListener(HEditHelper$IEditListener hEditHelper$IEditListener) {
        this.editListener = hEditHelper$IEditListener;
    }

    public void setOnItemClick(HEditHelper$IOnItemClick hEditHelper$IOnItemClick) {
        this.onItemClick = hEditHelper$IOnItemClick;
    }

    public boolean isEdit() {
        return this.isEdit;
    }
}
