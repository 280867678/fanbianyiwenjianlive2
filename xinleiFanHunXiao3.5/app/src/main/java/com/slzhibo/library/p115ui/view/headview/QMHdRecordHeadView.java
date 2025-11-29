package com.slzhibo.library.p115ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.slzhibo.library.C6134R;

/* renamed from: com.slzhibo.library.ui.view.headview.QMHdRecordHeadView */
/* loaded from: classes6.dex */
public class QMHdRecordHeadView extends LinearLayout {
    public QMHdRecordHeadView(Context context) {
        super(context);
        initView(context);
    }

    public QMHdRecordHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, C6134R.C6141layout.fq_layout_head_view_qm_hd_record, this);
    }
}
