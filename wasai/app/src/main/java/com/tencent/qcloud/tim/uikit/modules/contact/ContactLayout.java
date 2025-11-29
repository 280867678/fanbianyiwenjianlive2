package com.tencent.qcloud.tim.uikit.modules.contact;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.base.ITitleBarLayout;
import com.tencent.qcloud.tim.uikit.component.TitleBarLayout;
import com.tencent.qcloud.tim.uikit.modules.contact.interfaces.IContactLayout;

/* loaded from: classes.dex */
public class ContactLayout extends LinearLayout implements IContactLayout {
    private static final String TAG = "ContactLayout";
    private ContactListView mContactListView;
    private TitleBarLayout mTitleBar;

    @Override // com.tencent.qcloud.tim.uikit.base.ILayout
    public void setParentLayout(Object obj) {
    }

    public ContactLayout(Context context) {
        super(context);
        init();
    }

    public ContactLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public ContactLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        inflate(getContext(), C4267R.C4270layout.contact_layout, this);
        this.mTitleBar = (TitleBarLayout) findViewById(C4267R.C4269id.contact_titlebar);
        this.mTitleBar.setTitle(getResources().getString(C4267R.string.contact_title), ITitleBarLayout.POSITION.MIDDLE);
        this.mTitleBar.getLeftGroup().setVisibility(8);
        this.mTitleBar.getRightIcon().setImageResource(C4267R.C4268drawable.conversation_more);
        this.mContactListView = (ContactListView) findViewById(C4267R.C4269id.contact_listview);
    }

    public void initDefault() {
        this.mContactListView.loadDataSource(4);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.contact.interfaces.IContactLayout
    public ContactListView getContactListView() {
        return this.mContactListView;
    }

    @Override // com.tencent.qcloud.tim.uikit.base.ILayout
    public TitleBarLayout getTitleBar() {
        return this.mTitleBar;
    }
}
