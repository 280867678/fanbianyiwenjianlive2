package com.one.cucumber.widget.component;

import android.content.Context;
import android.content.res.Resources;
import android.support.p022v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class AttentionStateButton extends AppCompatTextView {

    /* loaded from: classes4.dex */
    public enum AttentionState {
        FOLLOW,
        FOLLOWED,
        MUTUAL_FOLLOWED,
        EDIT_MY_PROFILE
    }

    public AttentionStateButton(Context context) {
        super(context);
        m34994a((AttributeSet) null);
    }

    public AttentionStateButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m34994a(attributeSet);
    }

    public AttentionStateButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m34994a(attributeSet);
    }

    /* renamed from: a */
    private void m34994a(AttributeSet attributeSet) {
        setGravity(17);
        setTextSize(2, 12.0f);
        setMinWidth(m34995a(70.0f));
        setMinHeight(m34995a(28.0f));
        setAttentionState(AttentionState.FOLLOW);
    }

    /* renamed from: a */
    private int m34995a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.widget.component.AttentionStateButton$1 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C110211 {

        /* renamed from: a */
        static final /* synthetic */ int[] f37726a = new int[AttentionState.values().length];

        static {
            try {
                f37726a[AttentionState.EDIT_MY_PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37726a[AttentionState.MUTUAL_FOLLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37726a[AttentionState.FOLLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37726a[AttentionState.FOLLOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void setAttentionState(AttentionState attentionState) {
        int i = C110211.f37726a[attentionState.ordinal()];
        if (i == 1) {
            setText(C8607R.string.edit_my_profile);
            setTextColor(getResources().getColor(C8607R.color.dd_desc));
            setBackgroundResource(C8607R.C8609drawable.shape_attention_state_edit_my_profile);
        } else if (i == 2 || i == 3) {
            setText(C8607R.string.paid_attention);
            setTextColor(getResources().getColor(C8607R.color.dd_title));
            setBackgroundResource(C8607R.C8609drawable.shape_attention_state_followed);
        } else {
            setText(C8607R.string.attention_action);
            setTextColor(getResources().getColor(C8607R.color.dd_attention_btn));
            setBackgroundResource(C8607R.C8609drawable.shape_attention_state_follow);
        }
    }
}
