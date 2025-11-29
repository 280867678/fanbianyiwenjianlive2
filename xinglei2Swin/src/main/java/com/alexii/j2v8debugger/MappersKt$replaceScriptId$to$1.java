package com.alexii.j2v8debugger;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lkotlin/text/MatchResult;", "invoke"}, k = 3, mv = {1, 1, 16})
final class MappersKt$replaceScriptId$to$1 extends Lambda implements Function1<MatchResult, String> {
    final /* synthetic */ Map $scriptMap;

    MappersKt$replaceScriptId$to$1(Map map) {
        this.$scriptMap = map;
        super(1);
    }

    @NotNull
    public final String invoke(@NotNull MatchResult matchResult) {
        Intrinsics.checkParameterIsNotNull(matchResult, "it");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\"scriptId\":\"");
        Map map = this.$scriptMap;
        matchResult = matchResult.getGroups().get(1);
        stringBuilder.append((String) map.get(matchResult != null ? matchResult.getValue() : null));
        stringBuilder.append(Typography.quote);
        return stringBuilder.toString();
    }
}
