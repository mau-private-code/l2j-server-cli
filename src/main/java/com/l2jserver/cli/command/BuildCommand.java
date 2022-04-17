/*
 * Copyright © 2019 L2J Server
 *
 * This file is part of L2J Server.
 *
 * L2J Server is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * L2J Server is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
 * General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <http://www.gnu.org/licenses/>.
 */
package com.l2jserver.cli.command;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.l2jserver.cli.L2JServerCLI;

import picocli.CommandLine.Command;

/**
 * Build command.
 * @author Zoey76
 * @version 1.0.0
 */
@Command(name = "build", aliases = "b")
public class BuildCommand extends AbstractCommand {
    
    private static final Logger LOG = LoggerFactory.getLogger(BuildCommand.class);

    @Override
    public void run() {
        try {
            System.out.println("Building L2J Loginserver");
            Runtime.getRuntime().exec(L2JServerCLI.DEFAULT_LOGIN_SOURCE_DIR + "/mvnw install -DskipTests");

            System.out.println("Building L2J Gameserver");
            Runtime.getRuntime().exec(L2JServerCLI.DEFAULT_LOGIN_SOURCE_DIR + "/mvnw install -DskipTests");

            System.out.println("Building L2J DataPack");
            Runtime.getRuntime().exec(L2JServerCLI.DEFAULT_DATAPACK_SOURCE_DIR + "/mvnw compile -DskipTests");
        } catch (IOException e) {
            LOG.error("Unable to build the code!", e);
        }
    }
}
