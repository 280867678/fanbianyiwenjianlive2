package com.seven.movie.commonservice.permission;

import android.content.Context;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/seven/movie/commonservice/permission/PermissionCheckService;", "Lcom/seven/movie/commonservice/common/BizService;", "checkPermission", "", "context", "Landroid/content/Context;", XEditor.NODE_PREMISSION, "", "CommonService_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface PermissionCheckService extends BizService {
    boolean checkPermission(@Nullable Context context, int i);
}
