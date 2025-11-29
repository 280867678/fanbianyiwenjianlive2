package com.vector.update_app;

import android.text.TextUtils;
import java.io.Serializable;

public class UpdateAppBean implements Serializable {
    private static final long serialVersionUID = 1;
    private String apk_file_url;
    private boolean constraint;
    private boolean delta;
    private String fileName;
    private HttpManager httpManager;
    private boolean mDismissNotificationProgress;
    private boolean mHideDialog;
    private boolean mOnlyWifi;
    private boolean mShowIgnoreVersion;
    private String new_md5;
    private String new_version;
    private String origin_res;
    private String targetPath;
    private String target_size;
    private String update;
    private String update_def_dialog_title;
    private String update_log;

    public boolean isHideDialog() {
        return this.mHideDialog;
    }

    public void setHideDialog(boolean z) {
        this.mHideDialog = z;
    }

    public boolean isUpdate() {
        if (!TextUtils.isEmpty(this.update)) {
            if ("Yes".equals(this.update)) {
                return true;
            }
        }
        return false;
    }

    public HttpManager getHttpManager() {
        return this.httpManager;
    }

    public void setHttpManager(HttpManager httpManager) {
        this.httpManager = httpManager;
    }

    public String getTargetPath() {
        return this.targetPath;
    }

    public void setTargetPath(String str) {
        this.targetPath = str;
    }

    public boolean isConstraint() {
        return this.constraint;
    }

    public UpdateAppBean setConstraint(boolean z) {
        this.constraint = z;
        return this;
    }

    public String getUpdate() {
        return this.update;
    }

    public UpdateAppBean setUpdate(String str) {
        this.update = str;
        return this;
    }

    public String getNewVersion() {
        return this.new_version;
    }

    public UpdateAppBean setNewVersion(String str) {
        this.new_version = str;
        return this;
    }

    public String getFileName() {
        return this.fileName;
    }

    public UpdateAppBean setFileName(String str) {
        this.fileName = str;
        return this;
    }

    public String getApkFileUrl() {
        return this.apk_file_url;
    }

    public UpdateAppBean setApkFileUrl(String str) {
        this.apk_file_url = str;
        return this;
    }

    public String getUpdateLog() {
        return this.update_log;
    }

    public UpdateAppBean setUpdateLog(String str) {
        this.update_log = str;
        return this;
    }

    public String getUpdateDefDialogTitle() {
        return this.update_def_dialog_title;
    }

    public UpdateAppBean setUpdateDefDialogTitle(String str) {
        this.update_def_dialog_title = str;
        return this;
    }

    public boolean isDelta() {
        return this.delta;
    }

    public void setDelta(boolean z) {
        this.delta = z;
    }

    public String getNewMd5() {
        return this.new_md5;
    }

    public UpdateAppBean setNewMd5(String str) {
        this.new_md5 = str;
        return this;
    }

    public String getTargetSize() {
        return this.target_size;
    }

    public UpdateAppBean setTargetSize(String str) {
        this.target_size = str;
        return this;
    }

    public boolean isShowIgnoreVersion() {
        return this.mShowIgnoreVersion;
    }

    public void showIgnoreVersion(boolean z) {
        this.mShowIgnoreVersion = z;
    }

    public void dismissNotificationProgress(boolean z) {
        this.mDismissNotificationProgress = z;
    }

    public boolean isDismissNotificationProgress() {
        return this.mDismissNotificationProgress;
    }

    public boolean isOnlyWifi() {
        return this.mOnlyWifi;
    }

    public void setOnlyWifi(boolean z) {
        this.mOnlyWifi = z;
    }

    public String getOriginRes() {
        return this.origin_res;
    }

    public UpdateAppBean setOriginRes(String str) {
        this.origin_res = str;
        return this;
    }
}
