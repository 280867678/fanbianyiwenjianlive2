package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.wasai.apk.R;

/* renamed from: com.amap.api.a.a.fj */
/* loaded from: classes.dex */
public class BottomDialog extends BottomDialogBase implements View.OnClickListener {

    /* renamed from: a */
    private OfflineMapManager f9657a;

    /* renamed from: b */
    private View f9658b;

    /* renamed from: c */
    private TextView f9659c;

    /* renamed from: d */
    private TextView f9660d;

    /* renamed from: e */
    private TextView f9661e;

    /* renamed from: f */
    private TextView f9662f;

    /* renamed from: g */
    private int f9663g;

    /* renamed from: h */
    private String f9664h;

    public BottomDialog(Context context, OfflineMapManager offlineMapManager) {
        super(context);
        this.f9657a = offlineMapManager;
    }

    @Override // com.amap.api.p213a.p214a.BottomDialogBase
    /* renamed from: a */
    protected void mo15158a() {
        this.f9658b = ServiceUtils.m15124a(getContext(), R.array.group_join_type, null);
        setContentView(this.f9658b);
        this.f9658b.setOnClickListener(new View.OnClickListener() { // from class: com.amap.api.a.a.fj.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomDialog.this.dismiss();
            }
        });
        this.f9659c = (TextView) this.f9658b.findViewById(R.dimen.abc_action_bar_overflow_padding_end_material);
        this.f9660d = (TextView) this.f9658b.findViewById(R.dimen.abc_action_bar_overflow_padding_start_material);
        this.f9660d.setText("暂停下载");
        this.f9661e = (TextView) this.f9658b.findViewById(R.dimen.abc_action_bar_stacked_max_height);
        this.f9662f = (TextView) this.f9658b.findViewById(R.dimen.abc_action_bar_stacked_tab_max_width);
        this.f9660d.setOnClickListener(this);
        this.f9661e.setOnClickListener(this);
        this.f9662f.setOnClickListener(this);
    }

    /* renamed from: a */
    public void m15159a(int i, String str) {
        this.f9659c.setText(str);
        if (i == 0) {
            this.f9660d.setText("暂停下载");
            this.f9660d.setVisibility(0);
            this.f9661e.setText("取消下载");
        }
        if (i == 2) {
            this.f9660d.setVisibility(8);
            this.f9661e.setText("取消下载");
        } else if (i == -1 || i == 101 || i == 102 || i == 103) {
            this.f9660d.setText("继续下载");
            this.f9660d.setVisibility(0);
        } else if (i == 3) {
            this.f9660d.setVisibility(0);
            this.f9660d.setText("继续下载");
            this.f9661e.setText("取消下载");
        } else if (i == 4) {
            this.f9661e.setText("删除");
            this.f9660d.setVisibility(8);
        }
        this.f9663g = i;
        this.f9664h = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            int id = view.getId();
            if (id == R.dimen.abc_action_bar_overflow_padding_start_material) {
                if (this.f9663g == 0) {
                    this.f9660d.setText("继续下载");
                    this.f9657a.pause();
                } else if (this.f9663g == 3 || this.f9663g == -1 || this.f9663g == 101 || this.f9663g == 102 || this.f9663g == 103) {
                    this.f9660d.setText("暂停下载");
                    this.f9657a.downloadByCityName(this.f9664h);
                }
                dismiss();
            } else if (id == R.dimen.abc_action_bar_stacked_max_height) {
                if (!TextUtils.isEmpty(this.f9664h)) {
                    this.f9657a.remove(this.f9664h);
                    dismiss();
                }
            } else if (id == R.dimen.abc_action_bar_stacked_tab_max_width) {
                dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
