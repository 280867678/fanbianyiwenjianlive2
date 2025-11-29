package com.one.cucumber.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;

/* loaded from: classes4.dex */
public class NullMenuEditText extends EditText {
    /* renamed from: a */
    boolean m35255a() {
        return false;
    }

    /* renamed from: b */
    boolean m35254b() {
        return false;
    }

    /* renamed from: c */
    boolean m35253c() {
        return false;
    }

    /* renamed from: d */
    boolean m35252d() {
        return false;
    }

    /* renamed from: e */
    boolean m35251e() {
        return false;
    }

    /* renamed from: f */
    boolean m35250f() {
        return false;
    }

    @Override // android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        return true;
    }

    public NullMenuEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setLongClickable(false);
        setTextIsSelectable(false);
        setCustomSelectionActionModeCallback(new ActionMode.Callback() { // from class: com.one.cucumber.widget.NullMenuEditText.1
            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode actionMode) {
            }

            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }
        });
    }
}
