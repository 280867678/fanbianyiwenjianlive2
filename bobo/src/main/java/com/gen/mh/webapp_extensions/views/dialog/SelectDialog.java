package com.gen.mh.webapp_extensions.views.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.adapter.SheetAdapter;
import java.util.List;

public class SelectDialog extends Dialog {
    private List<String> mList;
    private RecyclerView rvRecyclerContent;
    private SheetAdapter sheetAdapter;
    private SheetCallBack sheetCallBack;

    public void setSheetCallBack(SheetCallBack sheetCallBack2) {
        this.sheetCallBack = sheetCallBack2;
    }

    public SelectDialog(@NonNull Context context) {
        super(context, R.style.clear_dialog_theme);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_web_sdk_sheet);
        getWindow().setLayout(-1, -2);
        getWindow().setGravity(80);
        initView();
        setupView();
        setCanceledOnTouchOutside(true);
    }

    private void initView() {
        this.rvRecyclerContent = (RecyclerView) findViewById(R.id.rv_recycler_content);
    }

    private void setupView() {
        this.rvRecyclerContent.setLayoutManager(new LinearLayoutManager(getContext()));
        this.sheetAdapter = new SheetAdapter();
        this.rvRecyclerContent.setAdapter(this.sheetAdapter);
        List<String> list = this.mList;
        if (list != null) {
            this.sheetAdapter.refreshData(list);
        }
        this.sheetAdapter.setSheetCallBack(new SheetCallBack() {
            /* class com.gen.mh.webapp_extensions.views.dialog.SelectDialog.AnonymousClass1 */

            @Override // com.gen.mh.webapp_extensions.views.dialog.SheetCallBack
            public void onCancel() {
            }

            @Override // com.gen.mh.webapp_extensions.views.dialog.SheetCallBack
            public void onSelect(int i, String str) {
                if (SelectDialog.this.sheetCallBack != null) {
                    SelectDialog.this.sheetCallBack.onSelect(i, str);
                }
                SelectDialog.this.dismiss();
            }
        });
        setOnCancelListener(new DialogInterface.OnCancelListener() {
            /* class com.gen.mh.webapp_extensions.views.dialog.SelectDialog.AnonymousClass2 */

            public void onCancel(DialogInterface dialogInterface) {
                if (SelectDialog.this.sheetCallBack != null) {
                    SelectDialog.this.sheetCallBack.onCancel();
                }
            }
        });
    }

    public void refreshData(List<String> list) {
        if (list != null) {
            this.mList = list;
        }
        SheetAdapter sheetAdapter2 = this.sheetAdapter;
        if (sheetAdapter2 != null) {
            sheetAdapter2.refreshData(this.mList);
        }
    }
}
