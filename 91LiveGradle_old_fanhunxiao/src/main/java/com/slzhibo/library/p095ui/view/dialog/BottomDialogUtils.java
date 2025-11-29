package com.slzhibo.library.p095ui.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.Nullable;
import android.support.p002v4.content.ContextCompat;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$style;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Marker;

/* renamed from: com.slzhibo.library.ui.view.dialog.BottomDialogUtils */
public class BottomDialogUtils {

    /* access modifiers changed from: package-private */
    /* renamed from: com.slzhibo.library.ui.view.dialog.BottomDialogUtils$1 */
    public final class View$OnClickListenerC36271 implements View.OnClickListener {
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.BottomDialogUtils$CountryCodeListener */
    public interface CountryCodeListener {
        void onCountryCodeListener(CountryCodeEntity countryCodeEntity, int i);
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.BottomDialogUtils$LiveBottomBannedMenuListener */
    public interface LiveBottomBannedMenuListener {
        void onLiveBottomBannedMenuListener(long j);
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

    public static void showBannedDialog(Context context, final LiveBottomBannedMenuListener liveBottomBannedMenuListener) {
        final Dialog dialog = new Dialog(context, R$style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R$layout.fq_dialog_live_banned, (ViewGroup) new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R$id.rv_operate);
        final BannedAdapter bannedAdapter = new BannedAdapter(R$layout.fq_item_list_banned_view, getBannedMenuList(context), null);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        bannedAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(bannedAdapter);
        bannedAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.BottomDialogUtils.C36283 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                bannedAdapter.setSelectedPosition(i);
            }
        });
        inflate.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.BottomDialogUtils.View$OnClickListenerC36294 */

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        inflate.findViewById(R$id.tv_submit).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.BottomDialogUtils.View$OnClickListenerC36305 */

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
        final Dialog dialog = new Dialog(context, R$style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R$layout.fq_dialog_country_code, (ViewGroup) new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R$id.rv_operate);
        final CountryCodeAdapter countryCodeAdapter = new CountryCodeAdapter(R$layout.fq_item_list_banned_view, list, null);
        inflate.findViewById(R$id.tv_dialog_title).setVisibility(4);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        countryCodeAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(countryCodeAdapter);
        countryCodeAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.BottomDialogUtils.C36316 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                countryCodeAdapter.setSelectedPosition(i);
            }
        });
        inflate.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.BottomDialogUtils.View$OnClickListenerC36327 */

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        inflate.findViewById(R$id.tv_submit).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.BottomDialogUtils.View$OnClickListenerC36338 */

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
        String[] stringArray = context.getResources().getStringArray(R$array.banned_text);
        for (int i = 0; i < stringArray.length; i++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[i];
            menuEntity.position = i;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.BottomDialogUtils$BannedAdapter */
    private static class BannedAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
        private int selectedPosition;

        /* synthetic */ BannedAdapter(int i, List list, View$OnClickListenerC36271 r3) {
            this(i, list);
        }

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

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private MenuEntity getSelectedItem() {
            return (MenuEntity) getItem(this.selectedPosition);
        }

        /* access modifiers changed from: protected */
        public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            boolean z = this.selectedPosition == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(R$id.tv_item_title, menuEntity.menuTitle).setBackgroundColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_list_item_bg_pressed : R$color.fq_list_item_bg_normal)).setTextColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_colorPrimary : R$color.fq_text_black));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.slzhibo.library.ui.view.dialog.BottomDialogUtils$CountryCodeAdapter */
    public static class CountryCodeAdapter extends BaseQuickAdapter<CountryCodeEntity, BaseViewHolder> {
        private int selectedPosition;

        /* synthetic */ CountryCodeAdapter(int i, List list, View$OnClickListenerC36271 r3) {
            this(i, list);
        }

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
            baseViewHolder.setText(R$id.tv_item_title, getCodeStr(countryCodeEntity)).setBackgroundColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_list_item_bg_pressed : R$color.fq_list_item_bg_normal)).setTextColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_colorPrimary : R$color.fq_text_black));
        }

        private String getCodeStr(CountryCodeEntity countryCodeEntity) {
            return countryCodeEntity.countryName + "(" + Marker.ANY_NON_NULL_MARKER + countryCodeEntity.countryCode + ")";
        }
    }
}
