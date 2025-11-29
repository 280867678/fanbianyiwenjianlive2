package com.mobsandgeeks.saripaar;

import android.content.Context;
import android.view.View;
import java.util.List;

public class ValidationError {
    private final List<Rule> failedRules;
    private final View view;

    ValidationError(View view, List<Rule> list) {
        this.view = view;
        this.failedRules = list;
    }

    public View getView() {
        return this.view;
    }

    public List<Rule> getFailedRules() {
        return this.failedRules;
    }

    public String getCollatedErrorMessage(Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Rule message : this.failedRules) {
            String trim = message.getMessage(context).trim();
            if (trim.length() > 0) {
                stringBuilder.append(trim);
                stringBuilder.append('\n');
            }
        }
        return stringBuilder.toString().trim();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ValidationError{view=");
        stringBuilder.append(this.view);
        stringBuilder.append(", failedRules=");
        stringBuilder.append(this.failedRules);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
