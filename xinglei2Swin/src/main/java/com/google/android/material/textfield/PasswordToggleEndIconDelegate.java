package com.google.android.material.textfield;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import com.google.android.material.R;
import com.google.android.material.textfield.TextInputLayout.OnEditTextAttachedListener;
import com.google.android.material.textfield.TextInputLayout.OnEndIconChangedListener;

class PasswordToggleEndIconDelegate extends EndIconDelegate {
    private final OnEditTextAttachedListener onEditTextAttachedListener = new OnEditTextAttachedListener() {
        public void onEditTextAttached(@NonNull TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout = PasswordToggleEndIconDelegate.this;
            textInputLayout.endIconView.setChecked(textInputLayout.hasPasswordTransformation() ^ 1);
            editText.removeTextChangedListener(PasswordToggleEndIconDelegate.this.textWatcher);
            editText.addTextChangedListener(PasswordToggleEndIconDelegate.this.textWatcher);
        }
    };
    private final OnEndIconChangedListener onEndIconChangedListener = new OnEndIconChangedListener() {
        public void onEndIconChanged(@NonNull TextInputLayout textInputLayout, int i) {
            textInputLayout = textInputLayout.getEditText();
            if (textInputLayout != null && i == 1) {
                textInputLayout.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    };
    private final TextWatcher textWatcher = new PasswordToggleEndIconDelegate$1(this);

    PasswordToggleEndIconDelegate(@NonNull TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    void initialize() {
        this.textInputLayout.setEndIconDrawable(AppCompatResources.getDrawable(this.context, R.drawable.design_password_eye));
        LinearLayout linearLayout = this.textInputLayout;
        linearLayout.setEndIconContentDescription(linearLayout.getResources().getText(R.string.password_toggle_content_description));
        this.textInputLayout.setEndIconOnClickListener(new PasswordToggleEndIconDelegate$4(this));
        this.textInputLayout.addOnEditTextAttachedListener(this.onEditTextAttachedListener);
        this.textInputLayout.addOnEndIconChangedListener(this.onEndIconChangedListener);
        EditText editText = this.textInputLayout.getEditText();
        if (isInputTypePassword(editText)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    private boolean hasPasswordTransformation() {
        EditText editText = this.textInputLayout.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private static boolean isInputTypePassword(EditText editText) {
        return (editText == null || !(editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224)) ? null : true;
    }
}
