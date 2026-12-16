/*
UnusedImports
processJavadoc = (default)true
violateExecutionOnNonTightHtml = (default)false


*/
package com.puppycrawl.tools.checkstyle.checks.imports.unusedimports;

import java.io.IOException;
import java.util.ArrayList; // violation 'Unused import - java.util.ArrayList.'
import java.util.Calendar;
import java.util.Date; // violation 'Unused import - java.util.Date.'
import java.util.HashMap; // violation 'Unused import - java.util.HashMap.'
import java.util.List;
import java.util.Map;
import java.util.Queue; // violation 'Unused import - java.util.Queue.'
import java.util.Set; // violation 'Unused import - java.util.Set.'

/// [List] and [a map][Map.Entry].
/// `[Set]` and [Queue](https://example.org).
/// [Date]: https://example.org
/// ```java
/// [ArrayList]
/// [List]: https://example.org
/// ````
/// @see Calendar
/// @throws IOException on failure
public class InputUnusedImportsMarkdown {
    void method() {
        /// [HashMap] is an ordinary comment inside a method body.
        System.out.println("hello");
    }
}
