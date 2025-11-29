package com.slzhibo.library.ui.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.slzhibo.library.R;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.dialog.BottomDialogUtils;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;

public class BottomDialogUtils {

    public interface BottomPromptMenuListener {
        void onCancel();

        void onSure();
    }

    public interface CountryCodeListener {
        void onCountryCodeListener(CountryCodeEntity countryCodeEntity, int i);
    }

    public interface LiveBottomBannedMenuListener {
        void onLiveBottomBannedMenuListener(long j);
    }

    public interface LiveBottomMoreMenuListener {
        void onLiveBottomLotteryMenuListener(BaseQuickAdapter<MenuEntity, BaseViewHolder> baseQuickAdapter, MenuEntity menuEntity, int i);

        void onLiveBottomMoreMenuListener(BaseQuickAdapter<MenuEntity, BaseViewHolder> baseQuickAdapter, MenuEntity menuEntity, int i);
    }

    public interface OnSpeakSettingListener {
        void speakSettingDone(boolean z, String str, String str2);
    }

    /* access modifiers changed from: private */
    public static long getBanndDuration(int i) {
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
        View inflate = LayoutInflater.from(context).inflate(R.layout.fq_layout_bottom_menu_view, (ViewGroup) new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.rv_operate);
        RecyclerView recyclerView2 = (RecyclerView) inflate.findViewById(R.id.rv_lottery);
        View findViewById = inflate.findViewById(R.id.v_divider);
        LiveBottomMenuAdapter liveBottomMenuAdapter = new LiveBottomMenuAdapter(R.layout.fq_item_bottom_menu_view, getMenuList(context, z));
        recyclerView.setLayoutManager(new GridLayoutManager(context, 4));
        recyclerView.addItemDecoration(new RVDividerGrid(context, 17170445));
        recyclerView.setAdapter(liveBottomMenuAdapter);
        liveBottomMenuAdapter.bindToRecyclerView(recyclerView);
        liveBottomMenuAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(dialog, liveBottomMoreMenuListener) {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$BottomDialogUtils$hHJ_F5a0Ug55CzWExwK6Q7D4p7o */
            private final /* synthetic */ Dialog f$0;
            private final /* synthetic */ BottomDialogUtils.LiveBottomMoreMenuListener f$1;

            {
                this.f$0 = r1;
                this.f$1 = r2;
            }

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BottomDialogUtils.lambda$getLiveBottomDialog$0(this.f$0, this.f$1, baseQuickAdapter, view, i);
            }
        });
        List<MenuEntity> lotteryMenuList = getLotteryMenuList(context);
        LiveBottomMenuAdapter liveBottomMenuAdapter2 = new LiveBottomMenuAdapter(R.layout.fq_item_bottom_menu_view, lotteryMenuList);
        recyclerView2.setLayoutManager(new GridLayoutManager(context, 4));
        recyclerView2.addItemDecoration(new RVDividerGrid(context, 17170445));
        recyclerView2.setAdapter(liveBottomMenuAdapter2);
        liveBottomMenuAdapter2.bindToRecyclerView(recyclerView2);
        liveBottomMenuAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(dialog, liveBottomMoreMenuListener) {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$BottomDialogUtils$lXg2cNfJZAXKxKnQTyDkr0E79w */
            private final /* synthetic */ Dialog f$0;
            private final /* synthetic */ BottomDialogUtils.LiveBottomMoreMenuListener f$1;

            {
                this.f$0 = r1;
                this.f$1 = r2;
            }

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BottomDialogUtils.lambda$getLiveBottomDialog$1(this.f$0, this.f$1, baseQuickAdapter, view, i);
            }
        });
        if (lotteryMenuList == null || lotteryMenuList.isEmpty()) {
            recyclerView2.setVisibility(8);
            findViewById.setVisibility(8);
        } else {
            recyclerView2.setVisibility(0);
            findViewById.setVisibility(0);
        }
        Window window = dialog.getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.height = -2;
                attributes.width = -1;
                attributes.dimAmount = 0.0f;
                attributes.gravity = 80;
                window.setAttributes(attributes);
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
            menuEntity.isSelected = !menuEntity.isSelected;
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
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] stringArray = context.getResources().getStringArray(R.array.live_more_menu_title);
        int[] iArr = {R.drawable.fq_icon_beauty_selector, R.drawable.fq_icon_microphone_selector, R.drawable.fq_icon_flashlight_selector, R.drawable.fq_icon_big_size_selector, R.drawable.fq_icon_mirror_black_selector, R.drawable.fq_icon_speak_setting_selector, R.drawable.fq_icon_modify_theme_selector, R.drawable.fq_icon_slogan_selector, R.drawable.fq_icon_gift_close_selector, R.drawable.fq_icon_popular_selector, R.drawable.fq_ic_anchor_pay};
        int[] iArr2 = {0, 1, 2, 3, 4, 5, 6, 7, 10, 8, 12};
        for (int i = 0; i < iArr.length; i++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.setMenuTitle(stringArray[i]);
            menuEntity.setMenuIcon(iArr[i]);
            menuEntity.setMenuType(iArr2[i]);
            if (iArr[i] == R.drawable.fq_icon_mirror_black_selector) {
                menuEntity.setSelected(z);
            }
            linkedHashMap.put(Integer.valueOf(iArr2[i]), menuEntity);
        }
        if (!SysConfigInfoManager.getInstance().isEnableSticker()) {
            linkedHashMap.remove(7);
        }
        Collection values = linkedHashMap.values();
        arrayList.clear();
        arrayList.addAll(values);
        return arrayList;
    }

    private static List<MenuEntity> getLotteryMenuList(Context context) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] stringArray = context.getResources().getStringArray(R.array.live_more_menu_lottery_title);
        int[] iArr = {R.drawable.fq_ic_qm_menu};
        int[] iArr2 = {13};
        for (int i = 0; i < iArr.length; i++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.setMenuTitle(stringArray[i]);
            menuEntity.setMenuIcon(iArr[i]);
            menuEntity.setMenuType(iArr2[i]);
            linkedHashMap.put(Integer.valueOf(iArr2[i]), menuEntity);
        }
        if (!SysConfigInfoManager.getInstance().isEnableQMInteract()) {
            linkedHashMap.remove(13);
        }
        Collection values = linkedHashMap.values();
        arrayList.clear();
        arrayList.addAll(values);
        return arrayList;
    }

    public static void showBottomSpeakSettingDialog(Context context, String str, String str2, boolean z, final OnSpeakSettingListener onSpeakSettingListener) {
        final HideSoftInputDialog hideSoftInputDialog = new HideSoftInputDialog(context, R.style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_bottom_speak_setting, (ViewGroup) new LinearLayout(context), false);
        final EditText editText = (EditText) inflate.findViewById(R.id.et_time_limit);
        final EditText editText2 = (EditText) inflate.findViewById(R.id.et_level);
        editText2.setText(str2);
        editText.setText(str);
        editText2.addTextChangedListener(inputWatch(editText2));
        final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cb_banned);
        checkBox.setChecked(z);
        inflate.findViewById(R.id.iv_done).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.BottomDialogUtils.AnonymousClass1 */

            public void onClick(View view) {
                hideSoftInputDialog.dismiss();
                if (onSpeakSettingListener != null) {
                    String obj = editText.getEditableText().toString();
                    if (TextUtils.isEmpty(obj)) {
                        obj = "1";
                    }
                    if (obj.length() == 2 && obj.startsWith("0")) {
                        obj = obj.substring(1, 2);
                    }
                    String obj2 = editText2.getEditableText().toString();
                    if (TextUtils.isEmpty(obj2)) {
                        obj2 = "1";
                    }
                    if (obj2.length() == 2 && obj2.startsWith("0")) {
                        obj2 = obj2.substring(1, 2);
                    }
                    onSpeakSettingListener.speakSettingDone(checkBox.isChecked(), obj, obj2);
                }
            }
        });
        Window window = hideSoftInputDialog.getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.height = -2;
                attributes.width = -1;
                attributes.dimAmount = 0.5f;
                attributes.gravity = 80;
                window.setAttributes(attributes);
            }
        }
        hideSoftInputDialog.setCanceledOnTouchOutside(true);
        hideSoftInputDialog.setContentView(inflate);
        hideSoftInputDialog.show();
    }

    private static TextWatcher inputWatch(final EditText editText) {
        return new TextWatcher() {
            /* class com.slzhibo.library.ui.view.dialog.BottomDialogUtils.AnonymousClass2 */
            private String outStr = "";

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String charSequence2 = charSequence.toString();
                if (charSequence2.length() == 1 && Integer.parseInt(charSequence2) >= 6) {
                    this.outStr = charSequence2;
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

    private static class LiveBottomMenuAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
        private LiveBottomMenuAdapter(int i, @Nullable List<MenuEntity> list) {
            super(i, list);
        }

        /* access modifiers changed from: protected */
        public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            baseViewHolder.setImageResource(R.id.iv_menu_icon, menuEntity.menuIcon).setText(R.id.tv_menu_title, menuEntity.menuTitle).getView(R.id.iv_menu_icon).setSelected(menuEntity.isSelected);
        }
    }

    private static class RVDividerGrid extends Y_DividerItemDecoration {
        private final int colorRes;
        private final Context context;

        private RVDividerGrid(Context context2, @ColorRes int i) {
            super(context2);
            this.context = context2;
            this.colorRes = i;
        }

        @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
        public Y_Divider getDivider(int i) {
            return new Y_DividerBuilder().setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 20.0f, 0.0f, 0.0f).setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 20.0f, 0.0f, 0.0f).create();
        }
    }

    public static void showBannedDialog(Context context, final LiveBottomBannedMenuListener liveBottomBannedMenuListener) {
        final Dialog dialog = new Dialog(context, R.style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R.layout.fq_dialog_live_banned, (ViewGroup) new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.rv_operate);
        final BannedAdapter bannedAdapter = new BannedAdapter(R.layout.fq_item_list_banned_view, getBannedMenuList(context));
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        bannedAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(bannedAdapter);
        bannedAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.BottomDialogUtils.AnonymousClass3 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                bannedAdapter.setSelectedPosition(i);
            }
        });
        inflate.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.BottomDialogUtils.AnonymousClass4 */

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        inflate.findViewById(R.id.tv_submit).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.BottomDialogUtils.AnonymousClass5 */

            public void onClick(View view) {
                MenuEntity selectedItem = bannedAdapter.getSelectedItem();
                if (selectedItem != null) {
                    dialog.dismiss();
                    LiveBottomBannedMenuListener liveBottomBannedMenuListener = liveBottomBannedMenuListener;
                    if (liveBottomBannedMenuListener != null) {
                        liveBottomBannedMenuListener.onLiveBottomBannedMenuListener(BottomDialogUtils.getBanndDuration(selectedItem.position));
                    }
                }
            }
        });
        Window window = dialog.getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.height = -2;
                attributes.width = -1;
                attributes.dimAmount = 0.5f;
                attributes.gravity = 80;
                window.setAttributes(attributes);
            }
        }
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(inflate);
        dialog.show();
    }

    public static Dialog showPhoneCountryCodeDialog(Context context, List<CountryCodeEntity> list, final CountryCodeListener countryCodeListener) {
        final Dialog dialog = new Dialog(context, R.style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R.layout.fq_dialog_country_code, (ViewGroup) new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.rv_operate);
        final CountryCodeAdapter countryCodeAdapter = new CountryCodeAdapter(R.layout.fq_item_list_banned_view, list);
        inflate.findViewById(R.id.tv_dialog_title).setVisibility(4);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        countryCodeAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(countryCodeAdapter);
        countryCodeAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.BottomDialogUtils.AnonymousClass6 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                countryCodeAdapter.setSelectedPosition(i);
            }
        });
        inflate.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.BottomDialogUtils.AnonymousClass7 */

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        inflate.findViewById(R.id.tv_submit).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.BottomDialogUtils.AnonymousClass8 */

            public void onClick(View view) {
                CountryCodeEntity selectedItem = countryCodeAdapter.getSelectedItem();
                if (selectedItem != null) {
                    dialog.dismiss();
                    CountryCodeListener countryCodeListener = countryCodeListener;
                    if (countryCodeListener != null) {
                        countryCodeListener.onCountryCodeListener(selectedItem, countryCodeAdapter.getSelectedPosition());
                    }
                }
            }
        });
        Window window = dialog.getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.height = -2;
                attributes.width = -1;
                attributes.dimAmount = 0.5f;
                attributes.gravity = 80;
                window.setAttributes(attributes);
            }
        }
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(inflate);
        dialog.show();
        return dialog;
    }

    private static List<MenuEntity> getBannedMenuList(Context context) {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(R.array.banned_text);
        for (int i = 0; i < stringArray.length; i++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[i];
            menuEntity.position = i;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    private static List<MenuEntity> getPhoneCountryCodeMenuList(Context context) {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(R.array.phone_country_code_key);
        String[] stringArray2 = context.getResources().getStringArray(R.array.phone_country_code_value);
        for (int i = 0; i < stringArray2.length; i++) {
            arrayList.add(new MenuEntity(stringArray2[i], stringArray[i]));
        }
        return arrayList;
    }

    private static class BannedAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
        private int selectedPosition;

        private BannedAdapter(int i, @Nullable List<MenuEntity> list) {
            super(i, list);
            this.selectedPosition = -1;
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private void setSelectedPosition(int i) {
            this.selectedPosition = i;
            notifyDataSetChanged();
        }

        public int getSelectedPosition() {
            return this.selectedPosition;
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private MenuEntity getSelectedItem() {
            return (MenuEntity) getItem(this.selectedPosition);
        }

        /* access modifiers changed from: protected */
        public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            boolean z = this.selectedPosition == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(R.id.tv_item_title, menuEntity.menuTitle).setBackgroundColor(R.id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R.color.fq_list_item_bg_pressed : R.color.fq_list_item_bg_normal)).setTextColor(R.id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R.color.fq_colorPrimary : R.color.fq_text_black));
        }
    }

    /* access modifiers changed from: private */
    public static class CountryCodeAdapter extends BaseQuickAdapter<CountryCodeEntity, BaseViewHolder> {
        private int selectedPosition;

        private CountryCodeAdapter(int i, @Nullable List<CountryCodeEntity> list) {
            super(i, list);
            this.selectedPosition = -1;
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private void setSelectedPosition(int i) {
            this.selectedPosition = i;
            notifyDataSetChanged();
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private int getSelectedPosition() {
            return this.selectedPosition;
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private CountryCodeEntity getSelectedItem() {
            return (CountryCodeEntity) getItem(this.selectedPosition);
        }

        /* access modifiers changed from: protected */
        public void convert(BaseViewHolder baseViewHolder, CountryCodeEntity countryCodeEntity) {
            boolean z = this.selectedPosition == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(R.id.tv_item_title, getCodeStr(countryCodeEntity)).setBackgroundColor(R.id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R.color.fq_list_item_bg_pressed : R.color.fq_list_item_bg_normal)).setTextColor(R.id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R.color.fq_colorPrimary : R.color.fq_text_black));
        }

        private String getCodeStr(CountryCodeEntity countryCodeEntity) {
            return countryCodeEntity.countryName + "(" + "+" + countryCodeEntity.countryCode + ")";
        }
    }
}
