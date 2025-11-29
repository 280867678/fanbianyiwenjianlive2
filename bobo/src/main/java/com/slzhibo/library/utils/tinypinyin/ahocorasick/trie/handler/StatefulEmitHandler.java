package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Emit;
import java.util.List;

public interface StatefulEmitHandler extends EmitHandler {
    List<Emit> getEmits();
}
