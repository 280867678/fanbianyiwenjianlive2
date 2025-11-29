package com.seven.movie.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.C3954R;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class HEditListView extends FrameLayout {
    private IEditOperation editOperation;
    private boolean isEdit;
    private LinearLayout llOperationContainers;
    private TextView tvDeleteOperation;
    private TextView tvSelectOperation;

    /* loaded from: classes10.dex */
    public interface IEditOperation {
        void cancelEdit();

        void cancelSelectAll();

        void deleteSuccess();

        void excDelete();

        boolean isSelectAll();

        void selectAll();

        int selectCount();

        void showEdit();
    }

    public HEditListView(@NonNull Context context) {
        super(context);
    }

    public HEditListView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(C4053R.C4060layout.view_delete_view, (ViewGroup) this, true);
        initView();
        intEvent();
    }

    private void initView() {
        this.llOperationContainers = (LinearLayout) findViewById(C3954R.C3959id.ll_operator_containers);
        this.tvSelectOperation = (TextView) findViewById(C3954R.C3959id.tv_selected_all);
        this.tvDeleteOperation = (TextView) findViewById(C3954R.C3959id.tv_delete);
    }

    public void showEdit() {
        setVisibility(0);
        this.tvSelectOperation.setText("全选");
        this.tvDeleteOperation.setSelected(false);
        this.tvDeleteOperation.setText("删除");
        IEditOperation iEditOperation = this.editOperation;
        if (iEditOperation != null) {
            iEditOperation.showEdit();
        }
    }

    public void cancelEdit() {
        setVisibility(8);
        this.isEdit = false;
        IEditOperation iEditOperation = this.editOperation;
        if (iEditOperation != null) {
            iEditOperation.cancelEdit();
        }
    }

    public void showSelectView() {
        deleteViewCheckState();
    }

    public void intEvent() {
        this.tvSelectOperation.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.common.view.HEditListView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (HEditListView.this.editOperation.isSelectAll()) {
                    HEditListView.this.isEdit = false;
                    HEditListView.this.cancelSelectAll();
                    return;
                }
                HEditListView.this.isEdit = true;
                HEditListView.this.selectAll();
            }
        });
        this.tvDeleteOperation.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.common.view.HEditListView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (HEditListView.this.editOperation != null) {
                    HEditListView.this.editOperation.excDelete();
                }
            }
        });
    }

    public void deleteSuccess() {
        IEditOperation iEditOperation = this.editOperation;
        if (iEditOperation != null) {
            iEditOperation.deleteSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectAll() {
        IEditOperation iEditOperation = this.editOperation;
        if (iEditOperation != null) {
            iEditOperation.selectAll();
        }
        this.tvSelectOperation.setText("取消全选");
        deleteViewCheckState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelSelectAll() {
        IEditOperation iEditOperation = this.editOperation;
        if (iEditOperation != null) {
            iEditOperation.cancelSelectAll();
        }
        this.tvSelectOperation.setText("全选");
        deleteViewCheckState();
    }

    private void deleteViewCheckState() {
        String str;
        IEditOperation iEditOperation = this.editOperation;
        int selectCount = iEditOperation != null ? iEditOperation.selectCount() : 0;
        IEditOperation iEditOperation2 = this.editOperation;
        if (iEditOperation2 != null) {
            if (iEditOperation2.isSelectAll()) {
                this.tvSelectOperation.setText("取消全选");
            } else {
                this.tvSelectOperation.setText("全选");
            }
        }
        if (selectCount == 0) {
            this.tvDeleteOperation.setSelected(false);
            str = "删除";
        } else {
            str = "删除(" + selectCount + ")";
            this.tvDeleteOperation.setSelected(true);
        }
        this.tvDeleteOperation.setText(str);
    }

    public void setEditOperation(IEditOperation iEditOperation) {
        this.editOperation = iEditOperation;
    }
}
