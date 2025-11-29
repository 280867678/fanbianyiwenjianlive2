package com.tencent.qcloud.tim.uikit.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.base.ITitleBarLayout;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import com.tencent.qcloud.tim.uikit.utils.ToastUtil;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SelectionActivity extends Activity {
    private static OnResultReturnListener sOnResultReturnListener;
    private EditText input;
    private int mSelectionType;
    private RadioGroup radioGroup;

    /* loaded from: classes.dex */
    public interface OnResultReturnListener {
        void onReturn(Object obj);
    }

    public static void startTextSelection(Context context, Bundle bundle, OnResultReturnListener onResultReturnListener) {
        bundle.putInt("type", 1);
        startSelection(context, bundle, onResultReturnListener);
    }

    public static void startListSelection(Context context, Bundle bundle, OnResultReturnListener onResultReturnListener) {
        bundle.putInt("type", 2);
        startSelection(context, bundle, onResultReturnListener);
    }

    private static void startSelection(Context context, Bundle bundle, OnResultReturnListener onResultReturnListener) {
        Intent intent = new Intent(context, SelectionActivity.class);
        intent.putExtra("content", bundle);
        intent.addFlags(268435456);
        context.startActivity(intent);
        sOnResultReturnListener = onResultReturnListener;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4267R.C4270layout.selection_activity);
        TitleBarLayout titleBarLayout = (TitleBarLayout) findViewById(C4267R.C4269id.edit_title_bar);
        this.radioGroup = (RadioGroup) findViewById(C4267R.C4269id.content_list_rg);
        this.input = (EditText) findViewById(C4267R.C4269id.edit_content_et);
        Bundle bundleExtra = getIntent().getBundleExtra("content");
        switch (bundleExtra.getInt("type")) {
            case 1:
                this.radioGroup.setVisibility(8);
                String string = bundleExtra.getString(TUIKitConstants.Selection.INIT_CONTENT);
                int i = bundleExtra.getInt(TUIKitConstants.Selection.LIMIT);
                if (!TextUtils.isEmpty(string)) {
                    this.input.setText(string);
                    this.input.setSelection(string.length());
                }
                if (i > 0) {
                    this.input.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
                    break;
                }
                break;
            case 2:
                this.input.setVisibility(8);
                ArrayList<String> stringArrayList = bundleExtra.getStringArrayList(TUIKitConstants.Selection.LIST);
                if (stringArrayList != null && stringArrayList.size() != 0) {
                    for (int i2 = 0; i2 < stringArrayList.size(); i2++) {
                        RadioButton radioButton = new RadioButton(this);
                        radioButton.setText(stringArrayList.get(i2));
                        radioButton.setId(i2);
                        this.radioGroup.addView(radioButton, i2, new ViewGroup.LayoutParams(-2, -2));
                    }
                    this.radioGroup.check(bundleExtra.getInt(TUIKitConstants.Selection.DEFAULT_SELECT_ITEM_INDEX));
                    this.radioGroup.invalidate();
                    break;
                } else {
                    return;
                }
            default:
                finish();
                return;
        }
        this.mSelectionType = bundleExtra.getInt("type");
        final String string2 = bundleExtra.getString("title");
        titleBarLayout.setTitle(string2, ITitleBarLayout.POSITION.MIDDLE);
        titleBarLayout.setOnLeftClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.component.SelectionActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SelectionActivity.this.finish();
            }
        });
        titleBarLayout.getRightIcon().setVisibility(8);
        titleBarLayout.getRightTitle().setText(getResources().getString(C4267R.string.sure));
        titleBarLayout.setOnRightClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.component.SelectionActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SelectionActivity.this.echoClick(string2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void echoClick(String str) {
        switch (this.mSelectionType) {
            case 1:
                if (!TextUtils.isEmpty(this.input.getText().toString()) || !str.equals(getResources().getString(C4267R.string.modify_group_name))) {
                    OnResultReturnListener onResultReturnListener = sOnResultReturnListener;
                    if (onResultReturnListener != null) {
                        onResultReturnListener.onReturn(this.input.getText().toString());
                        break;
                    }
                } else {
                    ToastUtil.toastLongMessage("没有输入昵称，请重新填写");
                    return;
                }
                break;
            case 2:
                OnResultReturnListener onResultReturnListener2 = sOnResultReturnListener;
                if (onResultReturnListener2 != null) {
                    onResultReturnListener2.onReturn(Integer.valueOf(this.radioGroup.getCheckedRadioButtonId()));
                    break;
                }
                break;
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        sOnResultReturnListener = null;
    }
}
