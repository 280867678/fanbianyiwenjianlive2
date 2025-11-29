package com.alexii.j2v8debugger;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m104d2 = {"<anonymous>", "", "it", "Lkotlin/text/MatchResult;", "invoke"}, m103k = 3, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
final class MappersKt$replaceScriptId$to$1 extends Lambda implements Function1<MatchResult, String> {
    final /* synthetic */ Map $scriptMap;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MappersKt$replaceScriptId$to$1(Map map) {
        super(1);
        this.$scriptMap = map;
    }

    @NotNull
    public final String invoke(@NotNull MatchResult it2) {
        Intrinsics.checkParameterIsNotNull(it2, "it");
        StringBuilder sb = new StringBuilder();
        sb.append("\"scriptId\":\"");
        Map map = this.$scriptMap;
        MatchGroup matchGroup = it2.getGroups().get(1);
        sb.append((String) map.get(matchGroup != null ? matchGroup.getValue() : null));
        sb.append(Typography.quote);
        return sb.toString();
    }
}
