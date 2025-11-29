package com.slzhibo.library.ui.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.ColorRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.slzhibo.library.R;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Marker;

public class BottomDialogUtils {

    private static class BannedAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
        private int selectedPosition;

        private BannedAdapter(int i, @Nullable List<MenuEntity> list) {
            super(i, list);
            this.selectedPosition = -1;
        }

        private void setSelectedPosition(int i) {
            this.selectedPosition = i;
            notifyDataSetChanged();
        }

        public int getSelectedPosition() {
            return this.selectedPosition;
        }

        private MenuEntity getSelectedItem() {
            return (MenuEntity) getItem(this.selectedPosition);
        }

        protected void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            Object obj = this.selectedPosition == baseViewHolder.getAdapterPosition() ? 1 : null;
            baseViewHolder.setText(R.id.tv_item_title, menuEntity.menuTitle).setBackgroundColor(R.id.tv_item_title, ContextCompat.getColor(this.mContext, obj != null ? R.color.fq_list_item_bg_pressed : R.color.fq_list_item_bg_normal)).setTextColor(R.id.tv_item_title, ContextCompat.getColor(this.mContext, obj != null ? R.color.fq_colorPrimary : R.color.fq_text_black));
        }
    }

    public interface BottomPromptMenuListener {
        void onCancel();

        void onSure();
    }

    private static class CountryCodeAdapter extends BaseQuickAdapter<CountryCodeEntity, BaseViewHolder> {
        private int selectedPosition;

        private CountryCodeAdapter(int i, @Nullable List<CountryCodeEntity> list) {
            super(i, list);
            this.selectedPosition = -1;
        }

        private void setSelectedPosition(int i) {
            this.selectedPosition = i;
            notifyDataSetChanged();
        }

        private int getSelectedPosition() {
            return this.selectedPosition;
        }

        private CountryCodeEntity getSelectedItem() {
            return (CountryCodeEntity) getItem(this.selectedPosition);
        }

        protected void convert(BaseViewHolder baseViewHolder, CountryCodeEntity countryCodeEntity) {
            Object obj = this.selectedPosition == baseViewHolder.getAdapterPosition() ? 1 : null;
            baseViewHolder.setText(R.id.tv_item_title, getCodeStr(countryCodeEntity)).setBackgroundColor(R.id.tv_item_title, ContextCompat.getColor(this.mContext, obj != null ? R.color.fq_list_item_bg_pressed : R.color.fq_list_item_bg_normal)).setTextColor(R.id.tv_item_title, ContextCompat.getColor(this.mContext, obj != null ? R.color.fq_colorPrimary : R.color.fq_text_black));
        }

        private String getCodeStr(CountryCodeEntity countryCodeEntity) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(countryCodeEntity.countryName);
            stringBuilder.append("(");
            stringBuilder.append(Marker.ANY_NON_NULL_MARKER);
            stringBuilder.append(countryCodeEntity.countryCode);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

    public interface CountryCodeListener {
        void onCountryCodeListener(CountryCodeEntity countryCodeEntity, int i);
    }

    public interface LiveBottomBannedMenuListener {
        void onLiveBottomBannedMenuListener(long j);
    }

    private static class LiveBottomMenuAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
        private LiveBottomMenuAdapter(int i, @Nullable List<MenuEntity> list) {
            super(i, list);
        }

        protected void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            baseViewHolder.setImageResource(R.id.iv_menu_icon, menuEntity.menuIcon).setText(R.id.tv_menu_title, menuEntity.menuTitle).getView(R.id.iv_menu_icon).setSelected(menuEntity.isSelected);
        }
    }

    public interface LiveBottomMoreMenuListener {
        void onLiveBottomLotteryMenuListener(BaseQuickAdapter<MenuEntity, BaseViewHolder> baseQuickAdapter, MenuEntity menuEntity, int i);

        void onLiveBottomMoreMenuListener(BaseQuickAdapter<MenuEntity, BaseViewHolder> baseQuickAdapter, MenuEntity menuEntity, int i);
    }

    public interface OnSpeakSettingListener {
        void speakSettingDone(boolean z, String str, String str2);
    }

    private static class RVDividerGrid extends Y_DividerItemDecoration {
        private final int colorRes;
        private final Context context;

        private RVDividerGrid(Context context, @ColorRes int i) {
            super(context);
            this.context = context;
            this.colorRes = i;
        }

        public Y_Divider getDivider(int i) {
            return new Y_DividerBuilder().setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 20.0f, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 20.0f, 0.0f, 0.0f).create();
        }
    }

    private static long getBanndDuration(int i) {
        switch (i) {
            case 0:
                return 900;
            case 1:
                return 1800;
            case 2:
                return 3600;
            case 3:
                return 28800;
            case 4:
                return TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC;
            case 5:
                return 259200;
            case 6:
                return 604800;
            case 7:
                return 2592000;
            default:
                return -1;
        }
    }

    private BottomDialogUtils() {
    }

    public static Dialog getLiveBottomDialog(Context context, boolean z, LiveBottomMoreMenuListener liveBottomMoreMenuListener) {
        Dialog dialog = new Dialog(context, R.style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R.layout.fq_layout_bottom_menu_view, new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.rv_operate);
        RecyclerView recyclerView2 = (RecyclerView) inflate.findViewById(R.id.rv_lottery);
        View findViewById = inflate.findViewById(R.id.v_divider);
        Adapter liveBottomMenuAdapter = new LiveBottomMenuAdapter(R.layout.fq_item_bottom_menu_view, getMenuList(context, z));
        recyclerView.setLayoutManager(new GridLayoutManager(context, 4));
        recyclerView.addItemDecoration(new RVDividerGrid(context, 17170445));
        recyclerView.setAdapter(liveBottomMenuAdapter);
        liveBottomMenuAdapter.bindToRecyclerView(recyclerView);
        liveBottomMenuAdapter.setOnItemClickListener(new -$$Lambda$BottomDialogUtils$hHJ_F5a0Ug55CzWExwK6Q7D4p7o(dialog, liveBottomMoreMenuListener));
        z = getLotteryMenuList(context);
        Adapter liveBottomMenuAdapter2 = new LiveBottomMenuAdapter(R.layout.fq_item_bottom_menu_view, z);
        recyclerView2.setLayoutManager(new GridLayoutManager(context, 4));
        recyclerView2.addItemDecoration(new RVDividerGrid(context, 17170445));
        recyclerView2.setAdapter(liveBottomMenuAdapter2);
        liveBottomMenuAdapter2.bindToRecyclerView(recyclerView2);
        liveBottomMenuAdapter2.setOnItemClickListener(new -$$Lambda$BottomDialogUtils$lXg2cN-fJZAXKxKnQTyDkr0E79w(dialog, liveBottomMoreMenuListener));
        if (z) {
            if (z.isEmpty() == null) {
                recyclerView2.setVisibility(0);
                findViewById.setVisibility(0);
                context = dialog.getWindow();
                if (context != null) {
                    context.getDecorView().setPadding(0, 0, 0, 0);
                    z = context.getAttributes();
                    if (z) {
                        z.height = -2;
                        z.width = -1;
                        z.dimAmount = null;
                        z.gravity = 80;
                        context.setAttributes(z);
                    }
                }
                dialog.setCanceledOnTouchOutside(true);
                dialog.setContentView(inflate);
                return dialog;
            }
        }
        recyclerView2.setVisibility(8);
        findViewById.setVisibility(8);
        context = dialog.getWindow();
        if (context != null) {
            context.getDecorView().setPadding(0, 0, 0, 0);
            z = context.getAttributes();
            if (z) {
                z.height = -2;
                z.width = -1;
                z.dimAmount = null;
                z.gravity = 80;
                context.setAttributes(z);
            }
        }
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(inflate);
        return dialog;
    }

    static /* synthetic */ void lambda$getLiveBottomDialog$0(Dialog dialog, LiveBottomMoreMenuListener liveBottomMoreMenuListener, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        dialog.dismiss();
        MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
        if (menuEntity != null) {
            menuEntity.isSelected ^= 1;
            baseQuickAdapter.setData(i, menuEntity);
            if (liveBottomMoreMenuListener != null) {
                liveBottomMoreMenuListener.onLiveBottomMoreMenuListener(baseQuickAdapter, menuEntity, i);
            }
        }
    }

    static /* synthetic */ void lambda$getLiveBottomDialog$1(Dialog dialog, LiveBottomMoreMenuListener liveBottomMoreMenuListener, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        dialog.dismiss();
        MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
        if (menuEntity != null) {
            baseQuickAdapter.setData(i, menuEntity);
            if (liveBottomMoreMenuListener != null) {
                liveBottomMoreMenuListener.onLiveBottomLotteryMenuListener(baseQuickAdapter, menuEntity, i);
            }
        }
    }

    private static List<MenuEntity> getMenuList(Context context, boolean z) {
        List<MenuEntity> arrayList = new ArrayList();
        Map linkedHashMap = new LinkedHashMap();
        context = context.getResources().getStringArray(R.array.live_more_menu_title);
        r3 = new int[11];
        int i = 0;
        r3[0] = R.drawable.fq_icon_beauty_selector;
        r3[1] = R.drawable.fq_icon_microphone_selector;
        r3[2] = R.drawable.fq_icon_flashlight_selector;
        r3[3] = R.drawable.fq_icon_big_size_selector;
        r3[4] = R.drawable.fq_icon_mirror_black_selector;
        r3[5] = R.drawable.fq_icon_speak_setting_selector;
        r3[6] = R.drawable.fq_icon_modify_theme_selector;
        r3[7] = R.drawable.fq_icon_slogan_selector;
        r3[8] = R.drawable.fq_icon_gift_close_selector;
        r3[9] = R.drawable.fq_icon_popular_selector;
        r3[10] = R.drawable.fq_ic_anchor_pay;
        int[] iArr = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 10, 8, 12};
        while (i < r3.length) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.setMenuTitle(context[i]);
            menuEntity.setMenuIcon(r3[i]);
            menuEntity.setMenuType(iArr[i]);
            if (r3[i] == R.drawable.fq_icon_mirror_black_selector) {
                menuEntity.setSelected(z);
            }
            linkedHashMap.put(Integer.valueOf(iArr[i]), menuEntity);
            i++;
        }
        if (SysConfigInfoManager.getInstance().isEnableSticker() == null) {
            linkedHashMap.remove(Integer.valueOf(7));
        }
        context = linkedHashMap.values();
        arrayList.clear();
        arrayList.addAll(context);
        return arrayList;
    }

    private static List<MenuEntity> getLotteryMenuList(Context context) {
        List<MenuEntity> arrayList = new ArrayList();
        Map linkedHashMap = new LinkedHashMap();
        context = context.getResources().getStringArray(R.array.live_more_menu_lottery_title);
        int[] iArr = new int[1];
        int i = 0;
        iArr[0] = R.drawable.fq_ic_qm_menu;
        int[] iArr2 = new int[]{13};
        while (i < iArr.length) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.setMenuTitle(context[i]);
            menuEntity.setMenuIcon(iArr[i]);
            menuEntity.setMenuType(iArr2[i]);
            linkedHashMap.put(Integer.valueOf(iArr2[i]), menuEntity);
            i++;
        }
        if (SysConfigInfoManager.getInstance().isEnableQMInteract() == null) {
            linkedHashMap.remove(Integer.valueOf(13));
        }
        context = linkedHashMap.values();
        arrayList.clear();
        arrayList.addAll(context);
        return arrayList;
    }

    public static void showBottomSpeakSettingDialog(Context context, String str, String str2, boolean z, OnSpeakSettingListener onSpeakSettingListener) {
        Dialog hideSoftInputDialog = new HideSoftInputDialog(context, R.style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_bottom_speak_setting, new LinearLayout(context), false);
        final EditText editText = (EditText) inflate.findViewById(R.id.et_time_limit);
        final EditText editText2 = (EditText) inflate.findViewById(R.id.et_level);
        editText2.setText(str2);
        editText.setText(str);
        editText2.addTextChangedListener(inputWatch(editText2));
        final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cb_banned);
        checkBox.setChecked(z);
        final Dialog dialog = hideSoftInputDialog;
        final OnSpeakSettingListener onSpeakSettingListener2 = onSpeakSettingListener;
        inflate.findViewById(R.id.iv_done).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                dialog.dismiss();
                if (onSpeakSettingListener2 != null) {
                    view = editText.getEditableText().toString();
                    String str = "1";
                    if (TextUtils.isEmpty(view)) {
                        view = str;
                    }
                    String str2 = "0";
                    if (view.length() == 2 && view.startsWith(str2)) {
                        view = view.substring(1, 2);
                    }
                    String obj = editText2.getEditableText().toString();
                    if (TextUtils.isEmpty(obj)) {
                        obj = str;
                    }
                    if (obj.length() == 2 && obj.startsWith(str2)) {
                        obj = obj.substring(1, 2);
                    }
                    onSpeakSettingListener2.speakSettingDone(checkBox.isChecked(), view, obj);
                }
            }
        });
        str = hideSoftInputDialog.getWindow();
        if (str != null) {
            str.getDecorView().setPadding(0, 0, 0, 0);
            context = str.getAttributes();
            if (context != null) {
                context.height = -2;
                context.width = -1;
                context.dimAmount = 0.5f;
                context.gravity = 80;
                str.setAttributes(context);
            }
        }
        hideSoftInputDialog.setCanceledOnTouchOutside(true);
        hideSoftInputDialog.setContentView(inflate);
        hideSoftInputDialog.show();
    }

    private static TextWatcher inputWatch(final EditText editText) {
        return new TextWatcher() {
            private String outStr = "";

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                charSequence = charSequence.toString();
                if (charSequence.length() == 1 && Integer.parseInt(charSequence) >= 6) {
                    this.outStr = charSequence;
                }
            }

            public void afterTextChanged(Editable editable) {
                if (NumberUtils.string2int(editable.toString()) > 60) {
                    editText.setText(this.outStr);
                    editText.setSelection(this.outStr.length());
                }
            }
        };
    }

    public static void showBannedDialog(Context context, final LiveBottomBannedMenuListener liveBottomBannedMenuListener) {
        final Dialog dialog = new Dialog(context, R.style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R.layout.fq_dialog_live_banned, new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.rv_operate);
        final Adapter bannedAdapter = new BannedAdapter(R.layout.fq_item_list_banned_view, getBannedMenuList(context));
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        bannedAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(bannedAdapter);
        bannedAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                bannedAdapter.setSelectedPosition(i);
            }
        });
        inflate.findViewById(R.id.tv_cancel).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        inflate.findViewById(R.id.tv_submit).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = bannedAdapter.getSelectedItem();
                if (view != null) {
                    dialog.dismiss();
                    LiveBottomBannedMenuListener liveBottomBannedMenuListener = liveBottomBannedMenuListener;
                    if (liveBottomBannedMenuListener != null) {
                        liveBottomBannedMenuListener.onLiveBottomBannedMenuListener(BottomDialogUtils.getBanndDuration(view.position));
                    }
                }
            }
        });
        context = dialog.getWindow();
        if (context != null) {
            context.getDecorView().setPadding(0, 0, 0, 0);
            liveBottomBannedMenuListener = context.getAttributes();
            if (liveBottomBannedMenuListener != null) {
                liveBottomBannedMenuListener.height = -2;
                liveBottomBannedMenuListener.width = -1;
                liveBottomBannedMenuListener.dimAmount = 0.5f;
                liveBottomBannedMenuListener.gravity = 80;
                context.setAttributes(liveBottomBannedMenuListener);
            }
        }
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(inflate);
        dialog.show();
    }

    public static Dialog showPhoneCountryCodeDialog(Context context, List<CountryCodeEntity> list, final CountryCodeListener countryCodeListener) {
        final Dialog dialog = new Dialog(context, R.style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R.layout.fq_dialog_country_code, new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.rv_operate);
        final Adapter countryCodeAdapter = new CountryCodeAdapter(R.layout.fq_item_list_banned_view, list);
        inflate.findViewById(R.id.tv_dialog_title).setVisibility(4);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        countryCodeAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(countryCodeAdapter);
        countryCodeAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                countryCodeAdapter.setSelectedPosition(i);
            }
        });
        inflate.findViewById(R.id.tv_cancel).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        inflate.findViewById(R.id.tv_submit).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = countryCodeAdapter.getSelectedItem();
                if (view != null) {
                    dialog.dismiss();
                    CountryCodeListener countryCodeListener = countryCodeListener;
                    if (countryCodeListener != null) {
                        countryCodeListener.onCountryCodeListener(view, countryCodeAdapter.getSelectedPosition());
                    }
                }
            }
        });
        context = dialog.getWindow();
        if (context != null) {
            context.getDecorView().setPadding(0, 0, 0, 0);
            list = context.getAttributes();
            if (list != null) {
                list.height = -2;
                list.width = -1;
                list.dimAmount = 0.5f;
                list.gravity = 80;
                context.setAttributes(list);
            }
        }
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(inflate);
        dialog.show();
        return dialog;
    }

    private static List<MenuEntity> getBannedMenuList(Context context) {
        List<MenuEntity> arrayList = new ArrayList();
        context = context.getResources().getStringArray(R.array.banned_text);
        for (int i = 0; i < context.length; i++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = context[i];
            menuEntity.position = i;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    private static List<MenuEntity> getPhoneCountryCodeMenuList(Context context) {
        List<MenuEntity> arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(R.array.phone_country_code_key);
        context = context.getResources().getStringArray(R.array.phone_country_code_value);
        for (int i = 0; i < context.length; i++) {
            arrayList.add(new MenuEntity(context[i], stringArray[i]));
        }
        return arrayList;
    }
}
