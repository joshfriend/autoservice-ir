// Copyright (C) 2026 FueledByCaffeine
// SPDX-License-Identifier: Apache-2.0
package com.fueledbycaffeine.autoservice.compiler

import java.io.File

object ClasspathBasedStandardLibrariesPathProvider : ClasspathBasedStandardLibrariesPathProviderBase() {
  // The compiler tests do not compile scripts.
  override fun scriptingCommonJarForTests(): File? = null
}
