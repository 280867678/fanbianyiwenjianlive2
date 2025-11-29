package com.slzhibo.library.ui.view.dialog.confirm;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class PermissionDialog extends BaseDialogFragment {
    public static final String CAMERA_TIP = "CAMERA_TIP";
    private static final String LOCATION_TIP = "LOCATION_TIP";
    public static final String MIC_TIP = "MIC_TIP";
    private static final String TIP_KEY = "TIP_KEY";

    public boolean getCancelOutside() {
        return false;
    }

    public static PermissionDialog newInstance(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(TIP_KEY, str);
        str = new PermissionDialog();
        str.setArguments(bundle);
        return str;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    public void initView(View view) {
        int i;
        CharSequence string;
        CharSequence string2;
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_content);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_sure);
        String argumentsString = getArgumentsString(TIP_KEY);
        int hashCode = argumentsString.hashCode();
        if (hashCode != -2034687759) {
            if (hashCode != -1525739423) {
                if (hashCode == 1773023843) {
                    if (argumentsString.equals(MIC_TIP)) {
                        i = 1;
                        if (i == 0) {
                            string = getString(R.string.fq_camera_bannd);
                            string2 = getString(R.string.fq_permission_camera_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
                        } else if (i == 1) {
                            string = getString(R.string.fq_mic_bannd);
                            string2 = getString(R.string.fq_permission_mic_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
                        } else if (i == 2) {
                            string = getString(R.string.fq_no_permission_location);
                            string2 = getString(R.string.fq_permission_location_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
                        } else {
                            return;
                        }
                        textView.setText(string);
                        textView2.setText(string2);
                        textView3.setText(R.string.fq_goto_setting);
                        textView3.setOnClickListener(new -$$Lambda$PermissionDialog$4nwYgj8wLZnKgW7kzv4ck4ntokU());
                        view.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$PermissionDialog$BJwRq6SzVvis6-YNAm0rLlC-XYs());
                    }
                }
            } else if (argumentsString.equals(CAMERA_TIP)) {
                i = 0;
                if (i == 0) {
                    string = getString(R.string.fq_camera_bannd);
                    string2 = getString(R.string.fq_permission_camera_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
                } else if (i == 1) {
                    string = getString(R.string.fq_mic_bannd);
                    string2 = getString(R.string.fq_permission_mic_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
                } else if (i == 2) {
                    string = getString(R.string.fq_no_permission_location);
                    string2 = getString(R.string.fq_permission_location_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
                } else {
                    return;
                }
                textView.setText(string);
                textView2.setText(string2);
                textView3.setText(R.string.fq_goto_setting);
                textView3.setOnClickListener(new -$$Lambda$PermissionDialog$4nwYgj8wLZnKgW7kzv4ck4ntokU());
                view.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$PermissionDialog$BJwRq6SzVvis6-YNAm0rLlC-XYs());
            }
        } else if (argumentsString.equals(LOCATION_TIP)) {
            i = 2;
            if (i == 0) {
                string = getString(R.string.fq_camera_bannd);
                string2 = getString(R.string.fq_permission_camera_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
            } else if (i == 1) {
                string = getString(R.string.fq_mic_bannd);
                string2 = getString(R.string.fq_permission_mic_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
            } else if (i == 2) {
                string = getString(R.string.fq_no_permission_location);
                string2 = getString(R.string.fq_permission_location_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
            } else {
                return;
            }
            textView.setText(string);
            textView2.setText(string2);
            textView3.setText(R.string.fq_goto_setting);
            textView3.setOnClickListener(new -$$Lambda$PermissionDialog$4nwYgj8wLZnKgW7kzv4ck4ntokU());
            view.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$PermissionDialog$BJwRq6SzVvis6-YNAm0rLlC-XYs());
        }
        i = -1;
        if (i == 0) {
            string = getString(R.string.fq_camera_bannd);
            string2 = getString(R.string.fq_permission_camera_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
        } else if (i == 1) {
            string = getString(R.string.fq_mic_bannd);
            string2 = getString(R.string.fq_permission_mic_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
        } else if (i == 2) {
            string = getString(R.string.fq_no_permission_location);
            string2 = getString(R.string.fq_permission_location_allow, new Object[]{this.mContext.getString(R.string.fq_live_sdk_app_name)});
        } else {
            return;
        }
        textView.setText(string);
        textView2.setText(string2);
        textView3.setText(R.string.fq_goto_setting);
        textView3.setOnClickListener(new -$$Lambda$PermissionDialog$4nwYgj8wLZnKgW7kzv4ck4ntokU());
        view.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$PermissionDialog$BJwRq6SzVvis6-YNAm0rLlC-XYs());
    }

    public /* synthetic */ void lambda$initView$0$PermissionDialog(View view) {
        dismiss();
        view = new Intent();
        view.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        view.addCategory("android.intent.category.DEFAULT");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("package:");
        stringBuilder.append(this.mDialogActivity.getPackageName());
        view.setData(Uri.parse(stringBuilder.toString()));
        view.addFlags(268435456);
        view.addFlags(1073741824);
        view.addFlags(8388608);
        startActivity(view);
        this.mDialogActivity.finish();
    }

    public /* synthetic */ void lambda$initView$1$PermissionDialog(View view) {
        dismiss();
        if (TextUtils.equals(getArgumentsString(TIP_KEY), LOCATION_TIP) == null) {
            getActivity().finish();
        }
    }

    public void show(FragmentManager fragmentManager) {
        super.show(fragmentManager, getArgumentsString(TIP_KEY));
    }
}
